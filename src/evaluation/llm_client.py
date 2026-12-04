import os
import re
import time
import requests
from dotenv import load_dotenv

load_dotenv()

GEMINI_KEY = os.getenv("GEMINI_API_KEY", "").strip()
COHERE_KEY = os.getenv("COHERE_API_KEY", "").strip()


def _estimate_tokens(text: str) -> int:
    return max(1, len(text) // 4)


def call_gemini(prompt: str, temperature: float = 0.2) -> dict:
    url = f"https://generativelanguage.googleapis.com/v1beta/models/gemini-flash-lite-latest:generateContent?key={GEMINI_KEY}"
    body = {
        "contents": [{"parts": [{"text": prompt}]}],
        "generationConfig": {"temperature": temperature},
    }
    t0 = time.time()
    r = requests.post(url, json=body, timeout=45)
    latency = time.time() - t0
    if r.status_code != 200:
        raise RuntimeError(f"Gemini error {r.status_code}: {r.text}")

    data = r.json()
    text = data["candidates"][0]["content"]["parts"][0]["text"]
    usage = data.get("usageMetadata", {})
    return {
        "text": text,
        "input_tokens": usage.get("promptTokenCount", _estimate_tokens(prompt)),
        "output_tokens": usage.get("candidatesTokenCount", _estimate_tokens(text)),
        "latency_s": round(latency, 3),
        "token_exact": "promptTokenCount" in usage,
    }


def call_cohere(prompt: str, temperature: float = 0.2) -> dict:
    url = "https://api.cohere.com/v2/chat"
    headers = {"Authorization": f"Bearer {COHERE_KEY}", "Content-Type": "application/json"}
    body = {
        "model": "command-r-08-2024",
        "messages": [{"role": "user", "content": prompt}],
        "temperature": temperature,
    }
    t0 = time.time()
    r = requests.post(url, headers=headers, json=body, timeout=45)
    latency = time.time() - t0
    if r.status_code != 200:
        raise RuntimeError(f"Cohere error {r.status_code}: {r.text}")

    data = r.json()
    text = data["message"]["content"][0]["text"]
    tokens = data.get("usage", {}).get("tokens", {})
    return {
        "text": text,
        "input_tokens": tokens.get("input_tokens", _estimate_tokens(prompt)),
        "output_tokens": tokens.get("output_tokens", _estimate_tokens(text)),
        "latency_s": round(latency, 3),
        "token_exact": "input_tokens" in tokens,
    }


def call_openai_fast(prompt: str, seed: int = 42) -> dict:
    url = "https://text.pollinations.ai/"
    headers = {"Content-Type": "application/json"}
    body = {
        "messages": [{"role": "user", "content": prompt}],
        "model": "openai-fast",
        "seed": seed,
    }
    t0 = time.time()
    r = requests.post(url, headers=headers, json=body, timeout=45)
    latency = time.time() - t0
    if r.status_code != 200:
        raise RuntimeError(f"OpenAI error {r.status_code}: {r.text}")

    text = r.text
    return {
        "text": text,
        "input_tokens": _estimate_tokens(prompt),
        "output_tokens": _estimate_tokens(text),
        "latency_s": round(latency, 3),
        "token_exact": False,  # Pollinations tra text thuan, uoc luong ~4 chars/token
    }


def query_llm(model_name: str, prompt: str, temperature: float = 0.2, seed: int = 42) -> dict:
    """Tra ve dict gom: text, input_tokens, output_tokens, latency_s, token_exact"""
    m = model_name.lower()
    if "gemini" in m:
        return call_gemini(prompt, temperature=temperature)
    elif "cohere" in m:
        return call_cohere(prompt, temperature=temperature)
    elif "openai" in m:
        return call_openai_fast(prompt, seed=seed)
    else:
        raise ValueError(f"Khong ho tro model: {model_name}")


def extract_java_code(response_text: str) -> str:
    match = re.search(r"```(?:java)?\s*(.*?)```", response_text, re.DOTALL)
    if match:
        return match.group(1).strip()
    return response_text.strip()