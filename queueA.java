package projextX;

// Queue using array

public class queueA {
	int[] arr;
	int front;
	int rear;
	int maxSize;
	
	queueA(int size) {
		arr = new int[size];
		this.front = -1;
		this.rear = -1;
		this.maxSize = size;
	}
	void isFull() {
		if(rear == maxSize-1) {
			System.out.println("queue is full");
		}
	}
	void isEmpty() {
		if(front == rear) {
			System.out.println("queue is empty");
		}
	}
	void enqueue(int data) {
		if(rear == maxSize-1) {
			isFull();
		}
		else {
			
			front=0;
			rear++; // 0, 1,2,3,4
			arr[rear] = data; // 11, 12
		}
	}
	 int dequeue() {
		if(front == rear) {
				isEmpty();
				return -1;
		}
		int val = arr[front];
		if(front == rear) {
			isEmpty();
			return -1;
		}
		else{
			front++;
		}
		return val; // 0,1,2,3,4
		
	}
	public static void main(String[] args) {
		queueA q = new queueA(10);
		/* q.enqueue(11);
		q.enqueue(12);
		q.enqueue(13); */ 

		System.out.println(q.dequeue());
		
	}

}
