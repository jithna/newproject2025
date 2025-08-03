package arrayprograms;
import java.util.LinkedList;
import java.util.ListIterator;
public class linkedList {
	

	    public static void main(String[] args) {
	        // Create a LinkedList of Strings
	        LinkedList<String> linkedList = new LinkedList<>();

	        // Add elements to the linked list
	        linkedList.add("A");
	        linkedList.add("B");
	        linkedList.add("D");
	        linkedList.add("O");
	        System.out.println(linkedList); // Output: [A, B, D, O]

	        // Insert "B" at index 4 and 5
	        linkedList.add(4, "B");
	        linkedList.add(5, "B");
	        System.out.println(linkedList); // Output: [A, B, D, O, B, B]

	        // Remove the first occurrence of "B"
	        linkedList.remove("B");

	        // Remove the element at index 0
	        linkedList.remove(0);
	        
	        
	        
	        
	        System.out.println(linkedList); // Output: [D ,O, B, B]

	        // Create a ListIterator to traverse the list
	        ListIterator<String> iterator = linkedList.listIterator();

	        // Iterate through the list and print each element
	        while (iterator.hasNext()) {
	            System.out.println(iterator.next());
	        }
	    }
	}
