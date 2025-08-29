package projextX;

import java.util.Arrays;
import java.util.Stack;

// stack using array

public class stackA {
	char stack[]; // char array
	int top;
	int capacity;
	
	public stackA() { // constructor
		capacity = 4;
		top = -1;
		stack = new char[capacity];
	}
	
	public boolean isEmpty() {
		return top == -1; // mean no element in the stack
	}
	
	public boolean isFull() {
		return top == capacity-1; // refer to index
	}
	
	void push(char item) {
		if(isFull()) {
			System.out.println("Stack is full");
		}
		else {
			stack[++top] = item;   // 0 = 5, 1 = 6 etc.
		}
	}
	
	char pop() { // remove the top element
		if(isEmpty()) {
			System.out.println("Stack is empty");
			
		}
		return stack[top--];  // remove the element first
		// after that decrement the position.(post decrement)
	}
	
	char peek() { // return peek element of the stack
		return stack[top]; // doesn't change the top position
	}
	
	
	public void print() {
		System.out.print("[");
		int count = 0;
		while(count <= top) {
			System.out.print(stack[count]);
			count++;
		}
		System.out.println("]");
	}
	
	public String reverseString(String str) {
		Stack<Character> stack = new Stack<>(); // create a empty stack
		char[] chars = str.toCharArray(); // str = abcd --> a|b|c|d each character is store in each index
		for(char c:chars) {
			stack.push(c); // a,b,c,d
		}
		for(int i = 0; i<str.length(); i++) {
			chars[i] = stack.pop(); // d,c,b,a
		}
		return new String(chars);
	}
	
	public int greaterNo(int[] arr) {
		int max = Integer.MIN_VALUE;
		for(int i = 0; i<arr.length; i++) {
			if(arr[i]>max) {
				max = arr[i];
			}
		}
		return max;
	}
	
	public int[] nextGreatElement(int[] arr) {
		int[] result = new int[arr.length];
		Stack<Integer> stack = new Stack<>();
		
		for(int i = arr.length-1; i>=0; i--) {
			while(!stack.isEmpty() && stack.peek() <= arr[i]) { // stack is not empty means go inside
					stack.pop();
			}
			
			// if stack is empty there is no greater element
			if(stack.isEmpty()) {
				result[i] = -1;
			}
			else {
				result[i] = stack.peek();
			}
			stack.push(arr[i]);
		}
		return result;
	}
	
	public boolean valid(String a) {
		Stack<Character> stack = new Stack<>();
		for(char c:a.toCharArray()) {
		  if(c=='('||c=='{'||c=='[') { // if it is opening bracket go inside it
			  stack.push(c); // after pushing going to the loop again
		  } 
		  else { // if it is closing bracket go inside it
				if(stack.isEmpty()) {
					return false;
				} else {
					char top = stack.peek(); // opening bracket will be stored inside top
					// where as c contain closing bracket and c is the loop variable
					if((c == ')' && top == '(') || (c == '}' && top == '{') || (c == ']' && top == '[')){
						stack.pop();
					} else {
						return false;
					}
				}
		  }
	    }
		return stack.isEmpty();
	}
	
	public static void main(String[] args) {
		
		// stack is a linear data structure
		 stackA s = new stackA();
		 s.push('a');
		 s.push('b');
		 s.push('c');
		 s.push('d'); // top
		
		// System.out.println(s.pop()); // d
		// System.out.println(s.pop()); // c
		// System.out.println(s.pop()); // b
		 /*
		 System.out.println(s.capacity); // 10
		 System.out.println(s.peek());
		 System.out.println(s.top);
		 s.print();
		 System.out.println(s.reverseString("bankai"));*/
		 int[] a = {5,4,7,3,8};
		 int[] res = s.nextGreatElement(a);
		 System.out.println(Arrays.toString(res));
		
	}
}
