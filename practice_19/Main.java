
import java.time.Duration;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter array size: ");
        int size = scanner.nextInt();

        System.out.print("Enter minimum value: ");
        int min = scanner.nextInt();

        System.out.print("Enter maximum value: ");
        int max = scanner.nextInt();

        System.out.println("Select sorting method:");
        System.out.println("1 - Ascending");
        System.out.println("2 - Descending");
        System.out.print("Your choice: ");
        int choice = scanner.nextInt();
        boolean ascending = (choice == 1);

        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt((max - min) + 1) + min;
        }

        System.out.println("\nArray before sorting:");
        printArray(array);

        LocalTime startTime = LocalTime.now();

        bubbleSort(array, ascending);

        LocalTime endTime = LocalTime.now();

        System.out.println("\nArray after sorting:");
        printArray(array);

        Duration duration = Duration.between(startTime, endTime);
        long nanos = duration.toNanos();
        long millis = duration.toMillis();

        System.out.printf("\nБуло відсортовано %d елементів за %d мс (%d нс).\n", size, millis, nanos);

        scanner.close();
    }

    public static void bubbleSort(int[] array, boolean ascending) {
        int n = array.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                boolean shouldSwap = ascending ? (array[j] > array[j + 1]) : (array[j] < array[j + 1]);

                if (shouldSwap) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    private static void printArray(int[] array) {
        if (array.length <= 50) {
            System.out.println(Arrays.toString(array));
        } else {
            System.out.print("[");
            for (int i = 0; i < 15; i++) {
                System.out.print(array[i] + ", ");
            }
            System.out.print("... ");
            for (int i = array.length - 15; i < array.length; i++) {
                System.out.print(array[i] + (i == array.length - 1 ? "" : ", "));
            }
            System.out.println("]");
        }
    }
}