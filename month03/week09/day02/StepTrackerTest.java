
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class StepTrackerTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class StepTrackerTest
{
    @Test
    public void testInitialStepsAreZero(){
        stepsTracker st = new StepTracker();
        assertEquals(0, st.getTotalSteps());
    }

    @Test
    public void testRecordValidSteps(){
        StepsTracker st = new StepsTracker();
        st.recordSteps(0, 5000);
        st.recordSteps(6, 7500);
        assertEquals(12500, st.getTotalSteps());
    }

    @Test void testInvalidDayOrNegativeStepsRejected(){
        StepTracker st = new StepsTracker();
        assertFalse(st.recordSteps(-1, 3000));
        assertFalse(st.recordSteps(7, 3000));
        assertFalse(st.recordSteps(-2, -100));
        assertFalse(0, getTotalSteps());
    }
    
    
}
