package array_vs_arraylist;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
	public static void main(String args[]) {
		// array store same collection same datatype objects
		
		// size is defined intially
		// array can hold primitive or objects like string
		
		// declare array
		String[] friendsArray = new String[4];
		
		// initialize array
		String[] friendsArray1 = {"ichigo","naruto","kakashi","shin chan"};
		
		// arrayList size is not specifed
		// arrayList - grows and shrinks automatically
		// arraylist can only hold objects
		// but supports wrapper types for primitive
		
		ArrayList<String> friendsArrayList = new ArrayList<>();
		
		// immutable list
		ArrayList<String> friendsArrayList1 = 
				new ArrayList<>(Arrays.asList("ichigo","naruto","kakashi","shin chan"));
		
		// [0][1][2][3]
		
		// to access a element
		System.out.println(friendsArray1[0]);
		System.out.println(friendsArrayList1.get(0));
		
		// to check length
		System.out.println(friendsArray1.length); // it's field
		System.out.println(friendsArrayList1.size()); // method call
		
		// add element
		// can't add elements in array
		friendsArrayList1.add("Mitchell"); // add at last
		System.out.println(friendsArrayList1.get(4));
		
		// Set an element
		friendsArray1[0] = "santner";
		System.out.println(friendsArray1[0]);
		friendsArrayList1.set(0, "kurasaki");
		System.out.println(friendsArrayList1.get(0));
		
		// remove elements from array
		// we can't do with array
		friendsArrayList1.remove(0);
		friendsArrayList1.remove("naruto");
		System.out.println(friendsArrayList1.get(0));
		
		// print
		System.out.println(friendsArray1);
		System.out.println(friendsArrayList1);
	}
}