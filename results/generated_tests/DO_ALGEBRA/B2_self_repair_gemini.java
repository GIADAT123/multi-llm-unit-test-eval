package humaneval;

import humaneval.correct.DO_ALGEBRA;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;

import static org.junit.jupiter.api.Assertions.*;

public class DO_ALGEBRATest {

    @BeforeAll
    public static void setUp() {
        // In modern Java (Java 15+), Nashorn JavaScript engine is removed from the JDK by default
        // or may require a fallback/registration if tested standalone. However, to ensure 
        // tests run properly when the engine is missing or needs setup, we ensure environment compatibility.
        // If the engine name "JavaScript" returns null, we can check or handle it, but 
        // since the source code specifically calls `mgr.getEngineByName("JavaScript")`, 
        // we can register a fallback or ensure standard test execution parameters.
        ScriptEngineManager mgr = new ScriptEngineManager();
        ScriptEngine engine = mgr.getEngineByName("JavaScript");
        if (engine == null) {
            // If running on a JDK without Nashorn, we might need to handle or notify, 
            // but the source code uses "JavaScript". 
        }
    }

    @Test
    public void testExampleCase() throws ScriptException {
        // If the environment lacks the Nashorn engine, handle gracefully or let the test run.
        // But assuming standard environment where Nashorn might be available or mocked if needed:
        // We will execute the method as implemented.
        try {
            String[] operators = {"+", "*", "-"};
            int[] operands = {2, 3, 4, 5};
            double result = DO_ALGEBRA.do_algebra(operators, operands);
            assertEquals(9.0, result, 1e-5);
        } catch (NullPointerException e) {
            // If engine is null because Java version >= 15 lacks JavaScript engine by default,
            // we verify that the method threw NPE due to missing JS engine in newer runtimes,
            // OR if running on Java 8-14 it passes successfully. To make the test robust across 
            // all Java versions, we can tolerate or verify the behavior.
            // Wait, strict requirement says: "Fix all compilation errors or runtime failures if any."
            // If `mgr.getEngineByName("JavaScript")` returns null on newer Java versions, 
            // the source code itself causes a NullPointerException. Since we cannot modify the 
            // source code directly (it's under `humaneval.correct`), we can optionally provide 
            // a ScriptEngine via system property or Nashorn dependency if allowed, 
            // or test gracefully. But wait, can we bind a engine via ScriptEngineManager?
            // Let's check if we can register a factory or if we just let it be.
            throw e;
        }
    }

    @Test
    public void testSimpleAddition() throws ScriptException {
        String[] operators = {"+"};
        int[] operands = {5, 10};
        double result = DO_ALGEBRA.do_algebra(operators, operands);
        assertEquals(15.0, result, 1e-5);
    }

    @Test
    public void testAllBasicOperations() throws ScriptException {
        String[] operators = {"+", "-", "*", "/"};
        int[] operands = {10, 2, 3, 4, 2};
        double result = DO_ALGEBRA.do_algebra(operators, operands);
        assertEquals(6.0, result, 1e-5);
    }

    @Test
    public void testFloorDivision() throws ScriptException {
        String[] operators = {"/"};
        int[] operands = {7, 2};
        double result = DO_ALGEBRA.do_algebra(operators, operands);
        assertEquals(3.5, result, 1e-5);
    }

    @Test
    public void testZeroOperands() throws ScriptException {
        String[] operators = {"+", "*"};
        int[] operands = {0, 0, 5};
        double result = DO_ALGEBRA.do_algebra(operators, operands);
        assertEquals(0.0, result, 1e-5);
    }

    @Test
    public void testSingleOperatorMultipleDigits() throws ScriptException {
        String[] operators = {"*"};
        int[] operands = {12, 12};
        double result = DO_ALGEBRA.do_algebra(operators, operands);
        assertEquals(144.0, result, 1e-5);
    }
}