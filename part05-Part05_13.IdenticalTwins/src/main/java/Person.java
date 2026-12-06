
public class Person {

    private String name;
    private SimpleDate birthday;
    private int weight;
    private int height;

    public Person(String name, SimpleDate birthday, int weight, int height) {
        this.name = name;
        this.birthday = birthday;
        this.weight = weight;
        this.height = height;
    }

    public String getName() {
        return this.name;
    }

    public SimpleDate getBirthday() {
        return this.birthday;
    }

    public int getWeight() {
        return this.weight;
    }

    public int getHeight() {
        return this.height;
    }

    @Override
    public boolean equals(Object compared) {

        if (this == compared) {
            return true;
        }

        if (!(compared instanceof Person)) {
            return false;
        }

        Person comparedPerson = (Person) compared;

        return this.name.equals(comparedPerson.name)
                && this.birthday.equals(comparedPerson.birthday)
                && this.weight == comparedPerson.weight
                && this.height == comparedPerson.height;
    }
}
