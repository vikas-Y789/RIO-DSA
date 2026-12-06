
public class HealthStation {

    private int weighings;

    public HealthStation() {
        this.weighings = 0;
    }

    // Part 1: Weighing people
    public int weigh(Person person) {
        this.weighings++;
        return person.getWeight();
    }

    // Part 2: Feeding people
    public void feed(Person person) {
        person.setWeight(person.getWeight() + 1);
    }

    // Part 3: Counting weighings
    public int weighings() {
        return this.weighings;
    }
}
