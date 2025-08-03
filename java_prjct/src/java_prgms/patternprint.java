package java_prgms;

public class patternprint {

	    public static void main(String args[]) {

	        // Command: int
	        // Variable declaration
	        int i, j, row = 6; // row = number of rows to print

	        // Command: for (outer loop)
	        // Loop through each row
	        for (i = 0; i < row; i++) {

	            // Command: for (inner loop)
	            // Loop through each column to print stars
	            for (j = 0; j <= i; j++) {
	                // Command: System.out.print()
	                // Print a star followed by a space
	                System.out.print("* ");
	            }

	            // Command: System.out.println()
	            // Moves to the next line after each row
	            System.out.println();
	        }
	    }
	}

