import java.util.Scanner;

public class Task3 {

    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int arraySize = inputScanner.nextInt();

        int[] numbers = new int[arraySize];

        System.out.println("Enter elements:");
        for (int index = 0; index < arraySize; index++) {
            numbers[index] = inputScanner.nextInt();
        }

        double medianValue = calculateMedianValue(numbers);

        System.out.println("Median: " + medianValue);
    }

    public static double calculateMedianValue(int[] numbers) {
        sortArrayAscending(numbers);

        int arrayLength = numbers.length;

        if (arrayLength % 2 == 1) {
            // odd length
            int middleIndex = arrayLength / 2;
            return numbers[middleIndex];
        } else {
            // even length
            int middleIndex1 = (arrayLength / 2) - 1;
            int middleIndex2 = arrayLength / 2;

            return (numbers[middleIndex1] + numbers[middleIndex2]) / 2.0;
        }
    }

    public static void sortArrayAscending(int[] numbers) {
        int arrayLength = numbers.length;

        for (int i = 0; i < arrayLength - 1; i++) {
            for (int j = 0; j < arrayLength - i - 1; j++) {
                if (numbers[j] > numbers[j + 1]) {
                    int temporaryValue = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temporaryValue;
                }
            }
        }
    }
}