package dsa;

import java.util.NoSuchElementException;

public class Dll {
	
	private ListNode head; // hold first node of dll
	private ListNode tail; // hold last node of dll
	private int length; // length of dll
	
	private class ListNode {
		private int data;
		private ListNode next; // next and previous value already pointed to null
		private ListNode previous;
		
		public ListNode(int data) {
			this.data = data;
		}
	}
	
	public Dll() { // initially dll is empty
		this.head = null;
		this.tail = null;
		this.length = 0;
	}
	
	public boolean isEmpty() { // if we call the method, it will run
		return length == 0; // return boolean value //(or) head == null
	}
	
	public int length() {
		return length;
	}
	
	// traverse in forward direction
	public void print() {
		ListNode temp = head;
		while(temp != null) {
			System.out.print(temp.data+"-->");
			temp = temp.next;
		}
		System.out.println("null");
	}
	
	// traverse in backward direction
	public void printb() {
		ListNode temp = tail;
		while(temp != null) {
			System.out.print(temp.data+"-->");
			temp = temp.previous;
		}
		System.out.println("null");
	}
	
	public void insertBegin(int value) {
		ListNode newNode = new ListNode(value);
		if(isEmpty()) {
			tail = newNode;
		} else {
			head.previous = newNode; // nn<--head
		}
		newNode.next = head; // nn-->head
		head = newNode;
		length++;
	}
	
	public void insertLast(int value) {
		// create new Node with given value
		ListNode newNode = new ListNode(value);
		if(isEmpty()) {
			head = newNode;
		} else {
			tail.next = newNode; // tail-->nn
		}
		newNode.previous = tail; // tail<--nn
		tail = newNode; // nn/tail
		length++;
	}
	
	public ListNode deleteFirst() {
		if(isEmpty()) {
			throw new NoSuchElementException();
		}
		ListNode temp = head;
		if(head == tail) {
			tail = null;
		} else {
			head.next.previous = null; // removing this link <--
		}
		head = head.next;
		temp.next = null; // removing this link -->
		length--;
		return temp; // return deleted value
	}
	
	public ListNode deleteLast() {
		if(isEmpty()) {
			throw new NoSuchElementException();
		}
		ListNode temp = tail;
		if(head == tail) {
			head = null;
		} else {
			tail.previous.next = null; // remove -->
		}
		tail = tail.previous;
		temp.previous = null; // remove <--
		length--;
		return temp;
	}
	
	public void insert(int pos,int value) {
		ListNode nn = new ListNode(value);
		if(pos < 0 || pos > length) {
			throw new IndexOutOfBoundsException("Invalid postion");
		}
		if(pos == 0) {
			insertBegin(value);
			return;
		}
		if(pos == length) {
			insertLast(value);
			return;
		}
		ListNode current = head;
		int count = 0;
		
		while(count < pos) {
			current = current.next;
			count++;
		}
		
		ListNode temp = current.previous;
		
		nn.next = current;
		temp.next = nn;
		
		nn.previous = temp;
		current.previous = nn;
		
		length++;
	}
	
	public ListNode delete(int pos) {
		
		if(pos < 0 || pos >= length) { // length - 6
			throw new IndexOutOfBoundsException("Invalid postion");
		} 
		
		if(pos == 0) {
			return deleteFirst();
		}
		
		if(pos == length-1) { // index - 0,1,2,3,4,5 (length - 6)
			return deleteLast();
		}
		
		ListNode temp = head;
		int count = 0;
		while(count < pos) {
			temp = temp.next;
			count++;
		}
		ListNode current = temp.previous;
		current.next = temp.next;
		temp.next.previous = current;
		
		temp.next = null;
		temp.previous = null;
		
		length--;
		return temp;
	}
	
	public static void main(String[] args) {
		Dll dll = new Dll();
		/*
		dll.insertLast(1);
		dll.insertLast(2);
		dll.insertLast(3);
		dll.insertLast(4);
		dll.insertLast(5); */
		
		dll.insertBegin(1);
		dll.insertBegin(2);
		dll.insertBegin(3);
		dll.insertBegin(4);
		dll.insertBegin(5);
		
		// dll.deleteFirst();
		// dll.deleteLast();
		
		dll.insert(5, 56);
		dll.delete(0);
		
		dll.print();
		dll.printb();
	}

}
