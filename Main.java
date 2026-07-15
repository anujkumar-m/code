import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Enter array size (for PxP array): ");
        int n = sc.nextInt();
        int[][] arr = new int[n][n];

        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++) {
                arr[i][j] = (rand.nextInt(8) + 1) * 2;
            }
        }

        System.out.println("\nGenerated 2D array:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++){
                System.out.printf("%4d", arr[i][j]);
            }
            System.out.println();
        }

        System.out.print("\nEnter a number to highlight (even number 2-16): ");
        int target = sc.nextInt();
        int count = 0;
        System.out.println("\nArray with " + target + " highlighted:");

        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                if (arr[i][j] == target) {
                    System.out.printf("[%2d] ", arr[i][j]);
                    count++;
                } else {
                    System.out.printf("%4d ", arr[i][j]);
                }
            }
            System.out.println();
        }
        System.out.println("\nNumber " + target + " appeared " + count + " time(s).");
    }
}