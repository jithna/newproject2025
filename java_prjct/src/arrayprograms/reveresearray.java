package arrayprograms;

import java.util.Scanner;

public class reveresearray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array limit:");
        int a = sc.nextInt();

        int[] arr = new int[a];
        System.out.println("Enter the array elements:");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        // Creating a new array to store reversed elements
        int[] arr2 = new int[a];

        for (int i = 0; i < arr.length; i++) {
            arr2[i] = arr[arr.length - 1 - i];
        }

        System.out.println("Reversed array is:");
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }

        sc.close(); // Always good practice to close the Scanner
    }
}
