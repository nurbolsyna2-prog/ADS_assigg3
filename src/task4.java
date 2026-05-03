import java.util.Scanner;

public class task4 {

    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        System.out.print("Enter number of packages: ");
        int numberOfPackages = inputScanner.nextInt();

        int[] weights = new int[numberOfPackages];

        System.out.println("Enter package weights:");
        for (int index = 0; index < numberOfPackages; index++) {
            weights[index] = inputScanner.nextInt();
        }

        System.out.print("Enter number of days: ");
        int numberOfDays = inputScanner.nextInt();

        int minimumCapacity = calculateMinimumShippingCapacity(weights, numberOfDays);

        System.out.println("Minimum capacity: " + minimumCapacity);
    }

    public static int calculateMinimumShippingCapacity(int[] weights, int numberOfDays) {
        int minimumCapacity = findMaximumWeight(weights);
        int maximumCapacity = calculateTotalWeight(weights);

        while (minimumCapacity < maximumCapacity) {
            int middleCapacity = minimumCapacity + (maximumCapacity - minimumCapacity) / 2;

            if (canShipWithinDays(weights, numberOfDays, middleCapacity)) {
                maximumCapacity = middleCapacity;
            } else {
                minimumCapacity = middleCapacity + 1;
            }
        }

        return minimumCapacity;
    }

    public static boolean canShipWithinDays(int[] weights, int numberOfDays, int capacity) {
        int requiredDays = 1;
        int currentLoad = 0;

        for (int index = 0; index < weights.length; index++) {
            if (currentLoad + weights[index] > capacity) {
                requiredDays++;
                currentLoad = 0;
            }

            currentLoad += weights[index];
        }

        return requiredDays <= numberOfDays;
    }

    public static int findMaximumWeight(int[] weights) {
        int maxWeight = weights[0];

        for (int index = 1; index < weights.length; index++) {
            if (weights[index] > maxWeight) {
                maxWeight = weights[index];
            }
        }

        return maxWeight;
    }

    public static int calculateTotalWeight(int[] weights) {
        int totalWeight = 0;

        for (int index = 0; index < weights.length; index++) {
            totalWeight += weights[index];
        }

        return totalWeight;
    }
}