package queue;

import java.util.LinkedList;
import java.util.Queue;

public class Main {

	public static void main(String[] args) {
		// queue - fifo data structure. fifo (max a line of people)
		//         a collection designed for holding elements prior to processing
		//         linear data structure
		
		// fifo - first in first out
		
		// add - enqueue, offer()
		// remove - dequeue, poll()
		
		// linked list or priority queue
		
		Queue<String> queue = new LinkedList<String>();
		
		System.out.println(queue.isEmpty());
		
		queue.offer("Karen");
		queue.offer("Chad");
		queue.offer("steve");
		queue.offer("Marold");
		
		// say length of queue
		System.out.println(queue.size());
		
		// show element present in front of line
		System.out.println(queue.peek()); 
		
		// whether given element present or not
		System.out.println(queue.contains("Marold"));
		
		// remove front element always
		queue.poll();
		queue.poll();
		
		// print queue
		System.out.println(queue);
		
		// queue used in keyboard buffer 
		// (letter should appear on the screen in the order they're pressed)
		// Printer queue (Print jobs should be completed in order)
		// used in LinkedLists , priorityQueue, breath first search  
	}

}
