package linkedList;

public class DoublyLinkedList <E>{
	Node head;
	Node tail;
	
	class Node{
		E data;
		Node next;
		Node prev;
		Node(E val){
			this.data = val;
			this.next = null;
			this.prev = null;
		}
	}
	
	DoublyLinkedList() {
		this.head = null;
		this.tail = null;
	}
	
	public void insertAtBegin(E val) {
		Node nn = new Node(val);
		nn.next = head; // nn point to head value
		if(head == null) {
			tail = nn;  // also be tail and head
		}
		else {
			head.prev = head;
		}
		head = nn; // change new node to head
	}
	
	public void insertAtEnd(E val) {
		Node nn = new Node(val);
		if(head == null) {
			head = nn;
			tail = nn;
		}
		else {
			Node temp = head;
			while(temp.next != null) {
				temp = temp.next;
			}
			temp.next = nn;
			nn.prev = temp;
		}
	}
	
	public void insertAtPos(int pos,E val) {
		Node nn = new Node(val);
		if(pos == 0) {
			insertAtBegin(val);
			return;
		}
		else {
			Node temp = head;
			Node prev1 = null;
			for(int i=0;i<pos-1;i++) {
				prev1 = temp;
				temp = temp.next;
			}
			
		}
	}
	
	
	public void display() {
		Node temp = head;
		while(temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.next;
		}
		System.out.println();
	}
	
	public static void main(String[] args) {
		DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
		list.insertAtBegin(10);
		list.insertAtBegin(9);
		list.insertAtBegin(8);
		list.insertAtBegin(7);
		list.display();
		list.insertAtEnd(11);
		list.insertAtEnd(12);
		list.insertAtEnd(13);
		list.display();
	}

}
