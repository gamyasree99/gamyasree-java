import java.util.Scanner;
import java.util.Arrays;
 class ArrayOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int maxSize = 100;
        int[] arr = new int[maxSize];
        int n;
        System.out.print("Enter number of elements: ");
        n = scanner.nextInt();
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        while (true) {
            System.out.println("\n--- Array Operations ---");
            System.out.println("1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Search");
            System.out.println("4. Sort");
            System.out.println("5. Display");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    if (n == maxSize) {
                        System.out.println("Array is full! Cannot insert.");
                        break;
                    }
                    System.out.print("Enter element to insert: ");
                    int element = scanner.nextInt();
                    System.out.print("Enter position (0 to " + n + "): ");
                    int pos = scanner.nextInt();

                    if (pos < 0 || pos > n) {
                        System.out.println("Invalid position!");
                        break;
                    }

                    for (int i = n; i > pos; i--) {
                        arr[i] = arr[i - 1];
                    }
                    arr[pos] = element;
                    n++;
                    System.out.println("Element inserted.");
                    break;
                case 2:
                    System.out.print("Enter element to delete: ");
                    int deleteVal = scanner.nextInt();
                    int index = -1;
                    for (int i = 0; i < n; i++) {
                        if (arr[i] == deleteVal) {
                            index = i;
                            break;
                        }
                    }
                    if (index == -1) {
                        System.out.println("Element not found!");
                    } else {
                        for (int i = index; i < n - 1; i++) {
                            arr[i] = arr[i + 1];
                        }
                        n--;
                        System.out.println("Element deleted.");
                    }
                    break;
                case 3:
                    System.out.print("Enter element to search: ");
                    int searchVal = scanner.nextInt();
                    boolean found = false;

                    for (int i = 0; i < n; i++) {
                        if (arr[i] == searchVal) {
                            System.out.println("Element found at index " + i);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Element not found.");
                    }
                    break;
                case 4:
                    Arrays.sort(arr, 0, n);
                    System.out.println("Array sorted in ascending order.");
                    break;
                case 5:
                    System.out.print("Array Elements: ");
                    for (int i = 0; i < n; i++) {
                        System.out.print(arr[i] + " ");
                    }
                    System.out.println();
                    break;
                case 6:
                    System.out.println("Exiting program.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
