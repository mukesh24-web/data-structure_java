package dynamicArray;

public class Main {

	public static void main(String[] args) {
		DynamicArray d = new DynamicArray();
		// System.out.println(d);
		// System.out.println("size: " + d.size());
		d.add("A"); // 0 size:1
		d.add("B"); // 1 size:2
		d.add("C"); // 2 size:3
		d.add("D"); // 3 size:4
		
		/*d.add("E"); // 4 size:5
		d.add("F"); // 5 size:6
		d.add("G"); // 6 size:7
		d.add("H"); // 7 size:8
		d.add("I"); // 8 size:9 */
		// d.add("J"); // 9 size:10
		d.insert(6, "X");
		d.delete("X");
		System.out.println(d.search("B")); // return the index
		
		System.out.println(d);
		System.out.println("size: " + d.size());
		System.out.println("capacity: " + d.capacity);
		
		
		
		// System.out.println("empty: "+d.isEmpty());

	}

}
