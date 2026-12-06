
import java.util.ArrayList;

public class BirdDatabase {

    private ArrayList<Bird> birds;

    public BirdDatabase() {
        birds = new ArrayList<>();
    }

    public void add(Bird bird) {
        birds.add(bird);
    }

    public Bird getBird(String name) {
        for (Bird bird : birds) {
            if (bird.getName().equals(name)) {
                return bird;
            }
        }
        return null;
    }

    public void observation(String name) {
        Bird bird = getBird(name);

        if (bird != null) {
            bird.addObservation();
        }
    }

    public void printAll() {
        for (Bird bird : birds) {
            System.out.println(bird);
        }
    }
}
