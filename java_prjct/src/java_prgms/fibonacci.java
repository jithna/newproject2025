// Command: package
// Declares that this class belongs to a package named 'java_prgms'
package java_prgms;
public class fibonacci {

   
    public static void main(String[] args) {

        // Command: int
        // Declare integer variables
        int n1 = 0, n2 = 1, n3, i, count = 10; // n1 and n2 are the first two Fibonacci numbers

        // Command: System.out.print()
        // Prints the first number (0) to the console without a newline
        System.out.print(n1+" " +n2); // Output starts with 0

        // Command: for loop
        // Loop starts from i = 2 because 0 and 1 are already printed
        for (i = 2; i < count; i++) {

            // Command: + (Addition operator)
            // Calculate the next number in the Fibonacci sequence
            n3 = n1 + n2;

            // Command: System.out.print()
            // Print the next number
            System.out.print(" " + n3);

            // Update values for the next loop iteration
            // Command: = (Assignment)
            n1 = n2;
            n2 = n3;
        }
    }
}
