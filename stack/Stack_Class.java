package stack;

import java.util.Stack;

public class Stack_Class {
	public static void main(String[] args) {
		// stack = LIFO data structure (Last in first out)
		//         stores objects into a sort of vertical tower
		//         push() to add to the top
		//         pop() to remove from the top
		
		Stack<String> stack = new Stack<>();
		// Stack<String> stack = new Stack<String>();
		
		//check stack is empty or not
		System.out.println(stack.empty());
		
		// add value into stack
		stack.push("Minecraft"); // bottom
		stack.push("God of War");
		stack.push("DOOM");
		stack.push("GTA V");
		stack.push("Borderlands"); // top
		
		//stack.pop(); // remove top
		
		// without removing top element it will show top element
		System.out.println(stack.peek());
		// String myFavGame = stack.pop();
		
		// System.out.println(stack.empty());
		
		// print all the element in list
		System.out.println(stack);
		// System.out.println(myFavGame);
		
		// show index value of search value
		System.out.println(stack.search("Borderlands")); // 1 element founded
		System.out.println(stack.search("DOOM"));
		System.out.println(stack.search("fallout76")); // -1 element not founded
		
		//   we can't store many value inside stack
		// undo / redo features in text editors
		// move back / forward through browser history
		// backtracking algorithm (maze, file directories)
		// calling functions(call stack)
		
		
		while(!stack.isEmpty()) {
			System.out.println(stack.pop());
		}
	}
}
