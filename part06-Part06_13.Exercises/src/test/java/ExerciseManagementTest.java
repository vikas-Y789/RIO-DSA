
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;

public class ExerciseManagementTest {

    private ExerciseManagement management;

    @Before
    public void initialize() {
        management = new ExerciseManagement();
    }

    @Test
    public void exerciseListEmptyAtTheBeginning() {
        assertEquals(0, management.exerciseList().size());
    }

    @Test
    public void addingExercisesGrowsListByOne() {
        management.add("Write an essay");
        assertEquals(1, management.exerciseList().size());
    }

    @Test
    public void addedExerciseIsInList() {
        management.add("Write an essay");
        assertTrue(management.exerciseList().contains("Write an essay"));
    }

    @Test
    public void exerciseCanBeMarkedAsCompleted() {
        management.add("Write an essay");
        management.markAsCompleted("Write an essay");
        assertTrue(management.isCompleted("Write an essay"));
    }

    @Test
    public void exerciseIsNotCompletedByDefault() {
        management.add("Write an essay");
        assertFalse(management.isCompleted("Write an essay"));
    }
}
