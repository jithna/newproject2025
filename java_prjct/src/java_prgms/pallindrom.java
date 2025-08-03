package java_prgms;

public class pallindrom {

	public static void main(String[] args) {
	
		        int r, sum = 0, temp;

		        // The number to be checked
		        int n = 454; // You can change this number to test others

		        // Save original number to compare later
		        temp = n;

		        // Command: while loop
		        // Runs as long as n > 0
		        while (n > 0) {

		            // Command: % (modulus operator)
		            // Gets the last digit of n
		            r = n % 10;

		            // Builds the reversed number
		            sum = (sum * 10) + r;

		            // Command: / (division)
		            // Removes the last digit from n
		            n = n / 10;
		        }

		        // Command: if-else
		        // Check if the original number is equal to the reversed one
		        if (temp == sum)
		            System.out.println("Palindrome number");
		        else
		            System.out.println("Not a palindrome");
		    }
		}

