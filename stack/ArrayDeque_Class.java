package stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDeque_Class {
	public static void main(String[] args) {
		Deque<Integer> s = new ArrayDeque<>();
		
		s.push(11);
		s.push(12);
		s.push(13);
		
		System.out.println(s);
		
		s.pop();
		System.out.println(s);
		s.pop();
		System.out.println(s);
	}
}
