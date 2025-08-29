package dsa;

import java.util.NoSuchElementException;

public class Cll {
	
	// CIRCULAR LINKED LIST : last node connect to first node
	
	private ListNode last;
	private int length;
	
	private class ListNode{ // creating a new inner class
		private int data;
		private ListNode next;
		
		public ListNode(int data) {
			this.data = data;
		}
	}
	
	public Cll() { // constructor
		last = null;
		length = 0;
	}
	
	public int length() {
		return length;
	}
	
	public boolean isEmpty() { // if call it will run
		return length==0; // return boolean value
	}
	
	public void createCircularLinkedList() {
		ListNode first = new ListNode(1);
		ListNode second = new ListNode(2);
		ListNode third = new ListNode(3);
		ListNode fourth = new ListNode(4);
		
		first.next = second;
		second.next = third;
		third.next = fourth;
		fourth.next = first;
		
		last = fourth;
		length = 4;
	}
	
	public void print() {
		if(last == null) { // If last node is pointing to null
			return; // finish the function // nothing will be printed in the terminal
		}
		ListNode first = last.next; // head
		while(first != last) {
			System.out.print(first.data + "-->");
			first = first.next; // jump first
		}
		// last data will be printed
		System.out.println(first.data);
	}
	
	public void insertBegin(int data) {
		ListNode temp = new ListNode(data);
		if(last == null) {
			last = temp;
			last.next = last; // form a loop
		} else {
			temp.next = last.next;
		}
		last.next = temp;
		length++;
	}
	
	public void insertEnd(int data) {
		ListNode temp = new ListNode(data);
		
		if(last == null) {
			last = temp;
			last.next = last; // form a loop
		}
		ListNode first = last.next;
		temp.next = first;
		last.next = temp;
		last = last.next;
		length++;
	}
	
	public ListNode removeFirstNode() {
		if(isEmpty()) {
			throw new NoSuchElementException("no element founded");
		}
		ListNode temp = last.next; //  first node
		last.next = temp.next;
		length--;
		return temp;
	}
	
	public ListNode removeLastNode() {
		if(isEmpty()) {
			throw new NoSuchElementException("no element founded");
		}
		if(last.next == last) {
			length--;
			return last;
		}
		ListNode current = last.next; // first node
		while(current.next != last) {
			current = current.next;
		}
		current.next = last.next;
		ListNode temp = last;
		temp.next = null;
		last = current;
		length--;
		return temp;
	}
	
	public ListNode removeAtPos(int val) {
		if(val>length-1) {
			throw new NoSuchElementException("loop number");
		}
		int count = 0;
		ListNode temp = last.next;
		ListNode prev = last;
		
		while(count!=val) {
			temp = temp.next;
			prev = prev.next;
			count++;
		}
		if(temp == last) {
			return removeLastNode();
		}
		
		prev.next = temp.next;
		temp.next = null;
		length--;
		return temp;
	}
	
	public static void main(String[] args) {
		Cll cll = new Cll();
		cll.createCircularLinkedList();
		/*cll.insertBegin(12);
		cll.insertEnd(16);
		cll.removeFirstNode();
		cll.print();*/
		
		/*
		cll.removeLastNode(); // 4 remove
		cll.removeLastNode(); // 3 remove
		cll.removeLastNode(); // 2 remove
		cll.removeLastNode(); // 1 remove
		cll.removeLastNode(); // throw error
		*/
		
		// cll.removeAtPos(2);
		// System.out.println(cll.length());
		/*
		cll.removeFirstNode(); // 1 remove
		cll.removeFirstNode(); // 2 remove
		cll.removeFirstNode(); // 3 remove
		cll.removeFirstNode(); // 4 remove
		cll.removeFirstNode(); // throw error
		*/
		
		
		
		cll.print();
	}

}
