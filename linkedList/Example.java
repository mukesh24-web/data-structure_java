package linkedList;

import java.util.Iterator;

public class Example <Q> implements Iterable<Q>{
	Node head;
	
	class Node{ // Node class
		Q data; // (or) int data
		Node next; // node object // pointer - address
		
		Node(Q val){ // Node(int val)
			data = val;
			next = null;
		}
	}
	
	public Example() {
		// intialize
		this.head = null; // head - null
	}
	
	public void insertBegin(Q val) {
		Node newNode = new Node(val);
		// newNode.data = value;
		
		if(head == null) {
			head = newNode;
		}
		else {						   // intially new node next is null
			newNode.next = head;       // new node next previous head
			head = newNode;            // new head equal new node             
		}
	}
	
	
	public Iterator<Q> iterator(){
		return new Iterator<Q>() {  // object
			Node temp = head;
			public boolean hasNext() {
				return temp != null;
			}
			public Q next() {
				Q val = temp.data;
				temp = temp.next;
				return val;
			}
		};
	}
	public static void main(String[] args) {
		
		Example<Integer> list = new Example<>();
		list.insertBegin(5); // 3
		list.insertBegin(7); // 2
		list.insertBegin(1); // 1
		list.insertBegin(2); // 0
		
		for(int a:list) {
			System.out.print(a+" ");
		}
		System.out.println();
		Iterator<Integer> it = list.iterator();
		while(it.hasNext()) {
			System.out.print(it.next()+" ");
		}

	}

}
