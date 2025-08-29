package stack;

public class Stackdemo {

	public static void main(String[] args) {
		StackArrayImplementation s = new StackArrayImplementation();
		 s.push(5);
		 s.push(6);
		 s.push(7);
		 s.push(8); // top
		
		 s.pop();
		 s.pop();
		System.out.println(s.pop());
	}

}
