package dsa;

public class Array {
	
	public void printArray(int[] arr) {
		int n = arr.length; // 5
		
		for(int i = 0; i<n; i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
	}
	
	public int[] removeEven(int[] arr) {
		int oddcount = 0;
		int n = arr.length; // 5
		for(int i = 0; i<n; i++) {
			if(arr[i] % 2 !=0) {
				oddcount++;
			}
		}
		
		int[] result = new int[oddcount];
		int index = 0; // for result array
		for(int i=0; i<n; i++) {
			if(arr[i] % 2 != 0) {
				result[index] = arr[i];
				index++;
			}
		}
		
		return result;
	}
	
	public int[] reverseArray(int start,int end, int[] arr) {
		// comparing index first - when start and end meet at same index the loop will stop
		// also when start > end loop will stop.
		while(start < end) {
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			start++;
			end--;
		}
		
		return arr;
	}
	
	public int findMinimum(int[] arr) {
		int min = arr[0];
		
		for(int i = 1; i<arr.length; i++) {
			if(arr[i] < min) {
				min = arr[i];
			}
		}
		return min;
	}
	
	public int findMaximum(int[] arr) {
		int max = arr[0];
		
		for(int i = 1; i<arr.length; i++) {
			if(arr[i] > max) {
				max = arr[i];
			}
		}
		return max;
	}
	
	public int findSecondMax(int[] arr) {
		int max = Integer.MIN_VALUE; // -2147483648
		int secondmax = Integer.MIN_VALUE;
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] > max) {
				secondmax = max;
				max = arr[i];
			}
			else if(arr[i] > secondmax && arr[i] != max) {
				secondmax = arr[i];
			}
		}
		return secondmax;
	}
	
	public int[] moveZeroToLast(int[] arr) {
		int j = 0;
		
		// where j point to 0 and i point to number.
		// arr[j] = 0 and arr[i] = 1,2,3,4...
		
		for(int i = 0; i<arr.length; i++) {
			if(arr[i] != 0 && arr[j] == 0) {
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
			}
			if(arr[j] != 0) {
				j++;
			}
		}
		return arr;
	}
	
	public int[] resize(int[] arr,int size) {
		int[] temp = new int[size];
		for(int i = 0; i<arr.length; i++) {
			temp[i] = arr[i];
		}
		return temp;
	}
	
	public int findMissingNumber(int[] arr) {
		int n = arr.length+1; // 7 + 1
		int sum = n*(n+1) / 2;
		for(int num:arr) {
			sum -= num;
		}
		return sum;
	}
	
	public boolean palindrome(String word) {
		char[] characters = word.toCharArray();
		int start = 0;
		int end = word.length()-1;
		while(start < end) {
			if(characters[start] == characters[end]) {
				start++;
				end--;
			}
			else {
				return false;
			}
		}
		return true;
	}
	
	public static void main(String[] args) {
		 Array arr = new Array();
		 int[] myArray = new int[5];
		 myArray[0] = 5;
		 myArray[1] = 6;
		 myArray[2] = 7;
		 int[] arr1 = {1,2,3,4,5,6,8,7,10};
		 int[] arr2 = {0,1,2,3,0,4,5};
		 arr.printArray(myArray);
		 arr.printArray(arr.removeEven(arr1));
		 arr.printArray(arr.reverseArray(0, arr1.length-1, arr1));
		 System.out.println(arr.findMinimum(arr1));
		 System.out.println(arr.findMaximum(arr1));
		 System.out.println(arr.findSecondMax(arr1));
		 arr.printArray(arr.moveZeroToLast(arr2));
		 arr.printArray(arr.resize(myArray, 10)); // old to new temp
		 System.out.println(arr.findMissingNumber(arr1)); // sequence number - missing number
		 System.out.println(arr.palindrome("mam"));
	}
}
