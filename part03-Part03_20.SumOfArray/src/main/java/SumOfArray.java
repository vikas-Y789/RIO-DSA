public class SumOfArray {

    public static int sumOfNumbersInArray(int[] array) {
        int sum = 0;

        for (int number : array) {
            sum += number;
        }

        return sum;
    }
}