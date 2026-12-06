
import java.util.ArrayList;

public class SimpleCollection {

    private String name;
    private ArrayList<String> values;

    public SimpleCollection(String name) {
        this.name = name;
        this.values = new ArrayList<>();
    }

    public void add(String value) {
        this.values.add(value);
    }

    public ArrayList<String> getValues() {
        return this.values;
    }

    public String longest() {
        if (this.values.isEmpty()) {
            return null;
        }

        String longest = this.values.get(0);

        for (String value : this.values) {
            if (value.length() > longest.length()) {
                longest = value;
            }
        }

        return longest;
    }
}
