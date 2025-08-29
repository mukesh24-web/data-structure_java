package dsa;

public class Sll {
	
	private ListNode head;
	
	private static class ListNode{
		
		private int data;
		private ListNode next;

		public ListNode(int data){ // setter
			this.data = data;
			this.next = null;
		}
	}
	
	public void display() {
		ListNode current = head;
		while(current != null) {
			System.out.print(current.data+" --> ");
			current = current.next; // jump
		}
		System.out.println("null");
	}
	
	public void display(ListNode a) {  // override method
		ListNode current = a;
		while(current != null) {
			System.out.print(current.data+" --> ");
			current = current.next;
		}
		System.out.println("null");
	}
	
	public int length() {
		ListNode current = head;
		int count = 0;
		while(current != null) {
			current  = current.next;
			count++;
		}
		return count;
	}
	
	public void insertAtStart(int data) {
		ListNode nn = new ListNode(data);
		if(head == null) {
			head = nn;
		}
		nn.next = head;
		head = nn;
	}
	
	public void insertAtEnd(int data) {
		ListNode nn = new ListNode(data);
		// ListNode current = head;
		if(head == null) {
			head = nn;
			return;
		}
		ListNode current = head;
		while(current.next != null) {
			current = current.next; // jump
		}
		current.next = nn;
	}
	
	public void insert(int position,int data) {
		if(position == 0) {
			insertAtStart(data);
			return;
		}
		else {
			ListNode nn = new ListNode(data);
			ListNode previous = head;
			int count = 1;
			while(count != position) {
				previous = previous.next;
				count++;
				
			}
			ListNode current = previous.next;
			nn.next = current;
			previous.next = nn;
		}
	}
	
	public int deleteFirst() {
		if(head == null) {
			throw new IllegalArgumentException("list is empty");
		}
		ListNode temp = head;
		head = head.next;
		temp.next = null;
		return temp.data;
	}
	
	public int deleteLast() {
		if(head == null) {
			throw new IllegalArgumentException("list is empty");
		}
		else if(head.next == null) {
			deleteFirst();
		}
		ListNode current = head;
		ListNode prev = null;
		while(current.next != null) {
			prev = current; // pointer
			current = current.next;
		}
		ListNode temp = current;
		prev.next = null;
		return temp.data;
	}
	
	public void deleteAtPostion(int position) {
		if(head == null) {
			throw new IllegalArgumentException("list is empty");
		}
		else if(position == 0) {
			deleteFirst();
			return;
		}
		ListNode current = head;
		int count  = 1;
		while(count != position) {
			current = current.next;
			count++;
		}
		ListNode temp = current.next;
		current.next = temp.next;
		temp.next = null;
	}
	
	public boolean search(int data) {
		ListNode current = head;
		while(current != null) {
			if(current.data == data) {
				return true;
			}
			current = current.next; // jump
		}
		return false;
	}
	
	public ListNode reverse() {
		if(head == null) {
			return head;
		}
		ListNode current = head;
		ListNode prev = null;
		ListNode next = null;
		while(current != null) {
			next = current.next;
			current.next = prev;
			prev = current;
			current = next;
		}
		return prev;
	}
	
	public ListNode middleVal() {
		if(head == null) {
			return null;
		}
		ListNode fastptr = head;
		ListNode slowptr = head;
		while(fastptr != null && fastptr.next != null) {
			slowptr = slowptr.next; // jump to next
			fastptr = fastptr.next.next;
		}
		return slowptr;
	}
	
	// search through backward side of the list in order to find index element
	public ListNode backwardSearch(int n) {
		if(head == null) {
			return null;
		}
		
		else if(n < 0) {
			throw new IllegalArgumentException("N should be 0 or greater than 0");
		}
		
		ListNode mainptr = head;
		ListNode refptr = head;
		int count = 0;
		while(count < n) {
			if(refptr == null) { // refptr goes to null postion it will throw a error like n = 5 but list length 
								 // is 3
				throw new IllegalArgumentException(n+" is  greater than number of nodes in list");
			}
			refptr = refptr.next;
			count++;
		}
		while(refptr.next != null) {
			refptr = refptr.next;
			mainptr = mainptr.next;
		}
		return mainptr;
	}
	
	public void removeDuplicates() {
		if(head == null) {
			return; // end the process
		}
		ListNode current = head;
		while(current != null && current.next != null) {
			if(current.data == current.next.data) {
				current.next = current.next.next;
			}
			else {
				current = current.next;
			}
		}
	}
	
	public ListNode sortedInsert(int Value) {
		
		if(head == null) {
			return null;
		}
		
		ListNode nn = new ListNode(Value);
		ListNode current = head;
		ListNode temp = null;
		
		while(current != null && current.data < nn.data) {
			temp = current;
			current = current.next;
		}
		
		nn.next = current;
		temp.next = nn;
		return head;
	}
	
	// remove particular value
	public void removeKey(int key) {
		ListNode current = head;
		ListNode temp = null;
		
		while(current != null && current.data != key) { // current data should not be null
			temp = current;
			current = current.next;
		}
		if(current == null) return;
		temp.next = current.next;
	}
	
	public boolean loopDetector() {
		ListNode fastPtr = head;
		ListNode slowPtr = head;
		while(fastPtr != null && fastPtr.next !=null) {
			fastPtr = fastPtr.next.next;
			slowPtr = slowPtr.next;
			if(fastPtr == slowPtr) {
				return true; // if fastptr and slowptr has same address
			}
		}
		return false;
	}
	
	public ListNode getLoopHead() {
		ListNode fastPtr = head;
		ListNode slowPtr = head;
		
		while(fastPtr != null && fastPtr.next != null) {
			fastPtr = fastPtr.next.next; // double jump
			slowPtr = slowPtr.next; // single jump
			if(fastPtr == slowPtr) {
				return getStartingNode(slowPtr);
			}
		}
		return null;
	}
	
	public ListNode getStartingNode(ListNode slowPtr) {
		ListNode temp = head;
		while(slowPtr != temp) {
			temp = temp.next;
			slowPtr = slowPtr.next;
		}
		return temp;
	}
	
	public void removeLoop() {
		ListNode fastPtr = head;
		ListNode slowPtr = head;
		
		while(fastPtr != null && fastPtr.next != null) {
			fastPtr = fastPtr.next.next;
			slowPtr = slowPtr.next;
			if(slowPtr == fastPtr) {
				helpToRemoveLoop(slowPtr);
				return;
			}
		}
	}
	
	public void helpToRemoveLoop(ListNode slowPtr) {
		ListNode temp = head;
		while(slowPtr.next != temp.next) {
			slowPtr = slowPtr.next;
			temp= temp.next;
		}
		slowPtr.next = null;
	}
	
	public static ListNode mergeSortedList(ListNode a,ListNode b) {
		ListNode dummy = new ListNode(0);
		ListNode tail = dummy;
		
		while(a != null && b != null) { // if one list exhausted it will come out of the loop
			if(a.data <= b.data) { // if a is smaller
				tail.next = a;
				a = a.next;
			} else {               // else b is smaller
				tail.next = b;
				b = b.next;
			}
			tail = tail.next;
		}
		
		if(a == null) {
			tail.next = b; //  if a is null add remaining b element
		}
		else {
			tail.next = a;
		}
		return dummy.next; // return the head of the list
	}
	
	public static ListNode add(ListNode a,ListNode b) {
		ListNode dummy = new ListNode(0);
		ListNode tail = dummy;
		int carry = 0;
		while(a != null || b != null) {
			int x = (a != null) ? a.data : 0; // if a is null then it is 0
			int y = (b != null) ? b.data : 0; // if b is null then it is 0
			int sum = carry + x + y; // 0+7+5
			carry = sum/10; // 12/10 = 1
			tail.next = new ListNode(sum%10); // 12%10 = 2 reminder
			tail = tail.next;
			if(a != null) a = a.next;
			if(b != null) b = b.next;
		}
		if(carry > 0) {
			tail.next = new ListNode(carry);
		}
		return dummy.next;
	}
	
	public static ListNode swap(ListNode a) {
		
		ListNode temp = a;
		ListNode current = temp.next;
		
		while(current != null && temp != null) {
			
			temp.next = current.next.next;
			current.next = temp;
			
			temp = temp.next.next;
			current = current.next.next;
			
		}
		return a;
	}

	public static void main(String[] args) {
		Sll sll = new Sll();
		
		sll.head = new ListNode(10); // assign private variable value
		ListNode second = new ListNode(12);
		ListNode third = new ListNode(11);
		ListNode fourth = new ListNode(10);
		ListNode  fifth = new ListNode(13);
		
		sll.head.next = second; // 10-113
		
		second.next = third;    // 10-11-12
		third.next = fourth;    // 10-11-12-13
		fourth.next = fifth;
		
		// fifth.next = third;  // loop
		
		/* -- remove it
		sll.display();
		System.out.println(sll.length());
		sll.insertAtStart(9);
		sll.insertAtEnd(14);
		sll.display();
		
		sll.insert(5, 100);
		sll.display();
		System.out.println(sll.deleteFirst());
		System.out.println(sll.deleteLast());
		
		sll.deleteAtPostion(4);
		sll.display();
		
		System.out.println(sll.search(12));
		*/
		
		/*
		ListNode reverseListHead = sll.reverse(); // head of the reverse list
		sll.display(reverseListHead);
		*/
		
		/*
		ListNode middleValue = sll.middleVal(); // odd 1 2 3 4 5 - 3 // even 1 2 3 4 - 3
		System.out.println("Middle value - "+ middleValue.data);
		*/
		/*
		ListNode backwardSearch = sll.backwardSearch(0);
		System.out.println("Backward search - "+backwardSearch.data);
		*/
		
		/*
		// remove duplicates from sorted list
		sll.display();
		sll.removeDuplicates();
		sll.display();
		
		sll.sortedInsert(14);
		sll.display();
		
		sll.removeKey(14);
		sll.display();
		*/
		
		/*
		System.out.println(sll.getLoopHead().data);
		sll.removeLoop();
		sll.display(); */
		
		/*
		Sll sll1 = new Sll();
		sll1.insertAtEnd(1);
		sll1.insertAtEnd(4);
		sll1.insertAtEnd(8);
		sll1.insertAtEnd(9);
		sll1.insertAtEnd(10);
		sll1.insertAtEnd(11);
		sll1.display();
		*/
		
		/*
		Sll sll2 = new Sll();		
		sll2.insertAtEnd(3);
		sll2.insertAtEnd(6);
		sll2.display(); */
		/*
		Sll result = new Sll();
		result.head = mergeSortedList(sll1.head, sll2.head);
		result.display();
		*/
		
		/*
		Sll addition = new Sll();
		addition.head = add(sll1.head, sll2.head);
		addition.display();
		*/
		
		/*
		Sll al = new Sll();
		al.head = swap(sll1.head);
		al.display();
		*/
	}
}