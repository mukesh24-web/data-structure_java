package dynamicArray;

public class DynamicArray {
	int size; // length of array // default it is 0
	int capacity = 10;
	Object[] array; // list of object
	
	public DynamicArray() {
		this.array = new Object[capacity]; 
	}
	
	public DynamicArray(int capacity) {
		this.capacity = capacity;
		this.array = new Object[capacity];
	}
	
	public void add(Object data) {
		if(size >=capacity) {
			grow();
		}
		array[size] = data;
		size++;
	}
	
	public int size() {
		return size;
	}
	
	public void insert(int index,Object data) { // insert at particular index
		if(size >= capacity) { // size if full mean go inside it
			grow();
		}
		// example:- size: 0,1,2,3,4,5,6,7,8 index: 5 (input)
		for(int i = size; i>index; i--) {
			array[i] = array[i - 1]; // shifting value to the higher index
		}
		array[index] = data;
		size++;
	}
	
	public void delete(Object data) {
		for(int i = 0;i<size; i++) { // we going loop through the entire list
			if(array[i] == data) { // if the particular index value is equal to the given data means go inside
				for(int j=0; j<(size-i-1);j++) {
					array[i+j] = array[i+j+1];
				}
				array[size - 1] = null;
				size--;
				if(size <=(int) (capacity/3)) {
					shrink();
				}
				break;
			}
		}
	}
	
	public int search(Object data) {
		for(int i=0;i<size;i++) {
			if(array[i] == data) {
				return i; // founded
			}
		}
		return -1; //  not founded
	}
	
	public void grow() {
		
	}
	
	public void shrink() {
		
	}
	
	public boolean isEmpty() {
		return size == 0; 
	}
	
	public String toString() {
		
		String string = "";
		
		for(int i=0; i<capacity; i++) {
			string += array[i] + ",";
		}
		if(string != "") { // to remove extra comma
			 string = "[" + string.substring(0, string.length() - 1) + "]"; 
		} else { // if the string is empty mean go inside
			string = "[]"; 
		}
		return string;
	}
}
