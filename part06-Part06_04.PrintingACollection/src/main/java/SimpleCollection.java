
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

    @Override
    public String toString() {
        if (this.values.isEmpty()) {
            return "The collection " + this.name + " is empty.";
        }

        String elementText;

        if (this.values.size() == 1) {
            elementText = " element:";
        } else {
            elementText = " elements:";
        }

        String result = "The collection " + this.name
                + " has " + this.values.size() + elementText + "\n";

        for (int i = 0; i < this.values.size(); i++) {
            result += this.values.get(i);

            if (i < this.values.size() - 1) {
                result += "\n";
            }
        }

        return result;
    }
}
