package linkedList;

import java.util.LinkedList;

public class Main {
	public static void main(String[] args) {
		// singly linkedlist - consist of collection node
		// node has {data and memory adress of next node}
		// insert - node pointing will change
		// bad at searching
		// O(n) - take more time propostional to input
		//for insert and delete 
		// O(1) - it will be constant (best)
		// node store in non-consecutve memory location
		// elements are linked with pointer
		
		// double linked list
		// node contain prev memory address,data ,next memory address
		// search forword and backward
		// use more storage than singly linked list
		
		
		LinkedList<String> linkedlist = new LinkedList<String>();
		
		// treat as stack:
		/*
		linkedlist.push("A");
		linkedlist.push("B");
		linkedlist.push("C");
		linkedlist.push("D");
		linkedlist.push("E");
		
		linkedlist.pop();
		*/
		
		//treat as queue:
		linkedlist.offer("A"); // 0
		linkedlist.offer("B"); // 1
		linkedlist.offer("C"); // 2
		linkedlist.offer("D"); // 3
		linkedlist.offer("E"); // 4
		
		// linkedlist.poll();
		
		// add at particular index
		linkedlist.add(4,"E");
		
		// it check from 0 index
		// remove only single 'E' element
		// from the linked list
		linkedlist.remove("E");
		
		// add head and tail element
		linkedlist.addFirst("0");
		linkedlist.addLast("F");
		
		// remove first and last element
		linkedlist.removeFirst();
		linkedlist.removeLast();
		
		// search with  linklist method
		System.out.println(linkedlist.indexOf("A"));
		System.out.println(linkedlist.peekFirst());
		System.out.println(linkedlist.peekLast());
		System.out.println(linkedlist);
		
		
		
		/*							Singly linked list
		 * 		  node				   node                node
		 *   [data | address ] -> [data | address ] -> [data | address ]
		 * 
		 * 							Doubly linked list
		 *  	  node				   node                node
		 *   [address| data | address ] <-> [address| data | address ] <-> [address| data | address ]
		 * 
		 * 
		 * */
	}
}
