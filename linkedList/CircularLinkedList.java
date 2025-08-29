package linkedList;


public class CircularLinkedList <E>{
	Node head;
	class Node{
		E data;
		Node next;
		Node prev;
		Node(E val){
			this.prev = null;
			this.data = val;
			this.next = null;
			
		}
	}
	public CircularLinkedList() {
		this.head = null;
	}
	
	public void insertAtEnd(E val) {
		Node nn = new Node(val);
		if(head == null) {
			head = nn;
		}
		else {
			Node temp = head;
			while(temp.next != null) {
				temp = temp.next;
			}
			temp.next = nn;
			nn.next = null;
			
		}
	}
	
	public void display() {
		Node temp = head;
		while(temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.next;
		}
		
		
	}
	
	public static void main(String[] args) {
		CircularLinkedList<Integer> list = new CircularLinkedList<>();
		list.insertAtEnd(10); // 0
		list.insertAtEnd(1);  // 1
		list.display();
	}

}