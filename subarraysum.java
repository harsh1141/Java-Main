import java.util.*;

public class subarraysum {

    public static void raja(int[] arr) {
        int target = 15;

        // Check all contiguous subarrays
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = i; j < arr.length; j++) {
                sum += arr[j]; // sum of subarray arr[i..j]
                if (sum == target) {
                    System.out.println("Subarray found from index " + i + " to " + j);
                    System.out.print("Subarray elements: ");
                    for (int k = i; k <= j; k++) {
                        System.out.print(arr[k] + " ");
                    }
                    System.out.println();
                    return; // stop after finding one subarray
                }
            }
        }

        System.out.println("No subarray found");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            System.out.println("Enter element " + (i + 1) + ":");
            arr[i] = sc.nextInt();
        }

        raja(arr);
    }
}
