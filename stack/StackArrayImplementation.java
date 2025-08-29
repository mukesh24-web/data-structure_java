 package stack;

public class StackArrayImplementation {
	int s[] = new int[10]; // char
	int topOfStack;
	
	public StackArrayImplementation() {
		topOfStack = -1;
	}
	
	void push(int item) {
		if(topOfStack == 9) {
			System.out.println("Stack is full");
		}
		else {
			s[++topOfStack] = item;   // 0 = 5, 1 = 6 etc.
		}
	}
	
	int pop() {
		if(topOfStack>=0) {
			return s[topOfStack--];  // remove the element first
			// after that decrement the position.(post decrement)
		}
		else {
			System.out.println("Stack is empty");
			return topOfStack;
		}
		
	}
	
}
