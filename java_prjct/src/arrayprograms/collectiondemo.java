package arrayprograms;

import java.util.Hashtable;
import java.util.Vector;

public class collectiondemo {
		  
	    public static void main(String[] args) {
	        int arr[] = new int[] { 1, 2, 3, 4 };               // Array
	        Vector<Integer> v = new Vector();                   // Vector
	        Hashtable<Integer, String> h = new Hashtable();     // Hashtable

	        v.addElement(1);       // Add element to vector
	        v.addElement(2);

	        h.put(1, "geeks");     // Put key-value pairs into hashtable
	        h.put(2, "4geeks");

	        System.out.println(arr[0]);       // Prints first element of array
	        System.out.println(v.elementAt(0)); // Prints first element of vector
	        System.out.println(h.get(1));      // Prints value for key 1 in hashtable
	    }
	}
