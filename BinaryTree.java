package dsa;

public class BinaryTree {
	private TreeNode root;
	private int length;
	public class TreeNode{
		private int data;
		private TreeNode left;
		private TreeNode right;
		public TreeNode(int data) {
			this.data = data;
			this.left = null;
			this.right = null;
		}
	}
	
	private BinaryTree(){
		this.root = null;
	}
	
	public static void main(String[] args) {
		
	}

}
