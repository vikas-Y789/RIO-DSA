
import java.util.ArrayList;

public class Searching {

    public static int linearSearch(ArrayList<Book> books, int searchedId) {

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == searchedId) {
                return i;
            }
        }

        return -1;
    }

    public static int binarySearch(ArrayList<Book> books, int searchedId) {

        int begin = 0;
        int end = books.size() - 1;

        while (begin <= end) {

            int middle = (begin + end) / 2;

            if (books.get(middle).getId() == searchedId) {
                return middle;
            }

            if (books.get(middle).getId() < searchedId) {
                begin = middle + 1;
            } else {
                end = middle - 1;
            }
        }

        return -1;
    }
}
