package projextX;

import java.util.LinkedList;
import java.util.Queue;
import java.util.NoSuchElementException;

// queue (FIFO)
// queue is a linear data structure
// insert are done at one end called as rear
// deletion are done at other end called as front
// first element inserted is the first one to be deleted

public class Queue_LL {
	
	private ListNode front;
	private ListNode rear;
	private int length;
	
	private class ListNode{
		private int data;
		private ListNode next;
		ListNode(int data){
			this.data = data;
			this.next = null;
		}
	}
	
	private Queue_LL() {
		this.front = null;
		this.rear = null;
		this.length = 0;
	}
	
	public int length() {
		return length;
	}
	
	public boolean isEmpty() {
		return length == 0;
	}
	
	public void enqueue(int data) {
		ListNode nn = new ListNode(data);
		if(isEmpty()) {
			front = nn;
		} else {
			rear.next = nn;
		}
		rear = nn;
		length++;
	}
	
	/*
	public ListNode removingLast() {
		if(isEmpty()) {
			throw new NoSuchElementException("Queue is empty");
		}
		
		if(front == rear) {
			front = null;
			rear = null;
			length--;
			return null;
		}
		ListNode temp = front;
		while(temp.next != rear) {
			temp = temp.next;
		}
		rear = temp;
		temp = temp.next;
		rear.next = null;
		length--;
		return temp;
	} */
	
	public int dequeue() {
		if(isEmpty()) {
			throw new NoSuchElementException("Queue is empty");
		}
		int result = front.data;
		front = front.next;
		if(front == null) {
			rear=null;
		}
		length--;
		return result;
	}
	
	public void print() {
		if(front == null) {
			return;
		}
		ListNode current = front;
		while(current!=null) {
			System.out.print(current.data + " ");
			current = current.next;
		}
		System.out.println();
	}
	
	public String[] BinaryNumbers(int n) {
		String[] result = new String[n];
		Queue<String> ql = new LinkedList<>(); // first the element added here
		ql.offer("1");
		for(int i=0; i<n; i++) {
			result[i] = ql.poll(); // each time one element goes to result array
			String n1 = result[i] + "0";
			String n2 = result[i] + "1";
			ql.offer(n1);
			ql.offer(n2);
		}
		return result;
	}
	
	public static void main(String[] args) {
		Queue_LL q = new Queue_LL();
		q.enqueue(10);
		q.enqueue(20);
		q.dequeue();
		q.print();
		
		String arr[] = q.BinaryNumbers(10);
		System.out.print("00" + " ");
		System.out.print('0');
		for(String a:arr) {
			System.out.print(a + " ");
		}
		System.out.println();
	}

}
