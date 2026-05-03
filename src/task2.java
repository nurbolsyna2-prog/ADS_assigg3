import java.util.Scanner;

public class task2 {

    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int arraySize = inputScanner.nextInt();

        int[] numbers = new int[arraySize];

        System.out.println("Enter elements:");
        for (int index = 0; index < arraySize; index++) {
            numbers[index] = inputScanner.nextInt();
        }

        System.out.print("Enter k (position): ");
        int kthPosition = inputScanner.nextInt();

        int kthSmallest = findKthSmallestElement(numbers, kthPosition);

        System.out.println("K-th smallest element: " + kthSmallest);
    }

    public static int findKthSmallestElement(int[] numbers, int kthPosition) {
        sortArrayAscending(numbers);

        return numbers[kthPosition - 1];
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
