package projextX;

// stack using Linked list

public class StackLL {
	
	private ListNode top; // default, top is pointing to null
	private int length;
	
	public class ListNode{
		private int data;
		private ListNode next;
		
		public ListNode(int data) {
			this.data = data;
		}
	}
	
	public StackLL() {
		top = null;
		length = 0;
	}
	
	public int length() {
		return length;
	}
	
	public void push(int val) {
		ListNode temp = new ListNode(val);		
		temp.next = top;
		top = temp;
		length++;
	}
	
	public ListNode pop() {
		ListNode temp = top;
		top = top.next;
		temp.next = null;
		length--;
		return temp;
	}
	
	public static void main(String[] args) {
		StackLL s = new StackLL();
		System.out.println(s.length());
		s.push(1);
		s.push(2);
		s.push(3);
		s.push(4);
		s.push(5);
		System.out.println(s.length());
	}

}
