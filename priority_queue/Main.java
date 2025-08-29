package priority_queue;

import java.util.Collections;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class Main {
	public static void main(String[] args) {
		// Priority queue - fifo data structure that serves elements
		//                  with the highest priorities first
		//                  before elements with lower priority
		
		Queue<Double> queue = new LinkedList<Double>();
		queue.offer(3.0);
		queue.offer(2.0);
		queue.offer(4.0);
		queue.offer(1.0);
		queue.offer(5.0);
		System.out.println(queue.isEmpty());
		while(!queue.isEmpty()) { // true mean go inside loop
			System.out.println(queue.poll());
		}
		
		// sort the numbers;
		Queue<Double> queue1 = new PriorityQueue<Double>();
		queue1.offer(3.0);
		queue1.offer(2.0);
		queue1.offer(4.0);
		queue1.offer(1.0);
		queue1.offer(5.0);
		// System.out.println(queue1.isEmpty());
		while(!queue1.isEmpty()) { // true mean go inside loop
			System.out.println(queue1.poll());
		}
		
		// print number or charecter  in reverse order
		Queue<Double> queue2 = new PriorityQueue<Double>(Collections.reverseOrder());
		queue2.offer(3.0);
		queue2.offer(2.0);
		queue2.offer(4.0);
		queue2.offer(1.0);
		queue2.offer(5.0);
		System.out.println(queue2.isEmpty());
		while(!queue2.isEmpty()) { // true mean go inside loop
			System.out.println(queue2.poll());
		}
	}
}
