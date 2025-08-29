package linkedList;
//              generics <T>
public class SinglyLinkedList <T>{
	
	Node head;
	
	class Node{ // Node class
		T data; // (or) int data
		Node next; // node object // pointer - address
		
		Node(T val){ // Node(int val)
			data = val;
			next = null;
		}
	}
	
	SinglyLinkedList(){
		// intialize
		this.head = null; // head - null
	}
	
	public void insertBegin(T val) {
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
	
	public void display() {
		Node temp = head;    // here temp is address
		//    5   =  5
		while(temp != null) {
			// 5 != null // true
			// 6 != null // true
			// null != null // false
			System.out.print(temp.data + " ");
			temp = temp.next; // jump to next node
		//    6  =  6
		//  null = null
			
		}
		System.out.println();
		System.out.println();
	}
	
	public void insertAtPostion(int pos,T val) {
		
		if(pos == 0) {
			insertBegin(val);
			return;
		}
		Node newNode = new Node(val);
		Node temp = head;
		
		//          0<0 - false
		//          1<0 - false
		//          0<1 - true
		for(int i=0;i<pos-1;i++) {
			temp = temp.next;        // go to previous node by jumping
			if(temp == null) {       // use exception instead of using 
				throw new IllegalArgumentException("Invalid postion " + pos); // actual null exception
			}
		}
		newNode.next = temp.next;
		temp.next = newNode;
	}
	
	
	public void deleteAtPos(int pos) {
		if(head == null) {
			throw new IndexOutOfBoundsException("List is empty");
			// System.out.println("empty list");
		}
		if(pos == 0) {
			// head = head.next;
			//   or
			Node temp = head;
			head = temp.next;
			temp.next = null;
		}
		else {
			Node temp = head.next;
			Node prev = head;
			//    or
		/*	Node temp = head;
			Node prev = null; */
			
			for(int i=0;i<pos-1;i++) {
				prev = temp;
				temp = temp.next;
			}
			prev.next = temp.next;
			temp.next = null;
		}
	}
	
	public void deleteAtBeginning() {
		if(head == null) {
			throw new IndexOutOfBoundsException("List is empty");
			// System.out.println("empty list");
		}
		head = head.next; // pointer will removed
	}
	
	public void deleteAtEnd() {
		Node temp = head;
		Node prev = null;
		
		while(temp.next != null) {
			prev = temp;
			temp = temp.next;
		}
		prev.next = temp.next;
		// temp.next = null;
	}
	public void get(int pos) {
		Node temp = head;
		for(int i=0; i<pos; i++) {
			temp = temp.next;
		}
		System.out.println(temp.data);
	}
	
	public void updateData(int pos,T value) {
		Node temp = head;
		for(int i = 0;i<pos;i++) {
			temp = temp.next;
		}
		temp.data = value;
	}
	
	public void insertAtEnd(T val) {
		Node nn = new Node(val);
		Node temp = head;
		while(temp.next != null) {
			temp = temp.next;
		}
		temp.next = nn;
		nn.next = null;
	}
	
	public int search(T val) {
		Node temp = head;
		int index = 0;
		while(temp.data != val) {
			temp = temp.next;
			index++;
		}
		return index;
	}
	
	public boolean contain(T val) {
		Node temp = head;
		
		// if data founded mean come outside otherwise continue search
		// and if node next is null come out of search
		while(temp.data != val && temp.next != null) {
			temp = temp.next;
		}
		if(temp.data == val) {
			return true;
		}
		else {
			return false;
		}	
	}
	
	public void length() {
		Node temp = head;
		int count = 0;
		while(temp != null) {
			count++;
			temp = temp.next;
		}
		System.out.println("length of list: "+ count);
	}
	
	public static void main(String[] args) {
		SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
		
		// <> - we can give any object or wrapped class inside it
		
		System.out.println("Initial linked list");
		list.insertBegin(5); // 3 // newNode become head
		list.insertBegin(7); // 2
		list.insertBegin(1); // 1
		list.insertBegin(2); // 0
		list.display();
		
		                           // 0 1 2 3 4
		list.insertAtPostion(1,6); // 2,6,1,7,5
		list.deleteAtPos(2); // 1 is removed
		list.display();
		
		
		System.out.println("Delete head and tail data");
		list.deleteAtBeginning(); // 2 is removed
		list.deleteAtEnd(); // 5 is remved
		list.display();
		
		
		System.out.println("Get a value present in that index");
		list.get(0);
		System.out.println();
		
		
		System.out.println("Update data");
		list.updateData(1,5);
		// list.get(1);
		list.display();
		
		
		System.out.println("Insert at end");
		list.insertAtEnd(4);
		list.display();
		
		
		System.out.println("Search element with actual value");
		System.out.println(list.search(5)+"\n");
		
		System.out.println("Wheather the element is present or not");
		System.out.println(list.contain(5) + "\n");
		
		list.length();
		
	}

}
