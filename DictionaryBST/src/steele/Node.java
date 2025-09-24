package steele;

/**
 * Node class for binary search tree
 */
public class Node {
	public String word; // word stored in the node
	public Node left; // left child node
	public Node right; // right child node
	
	/**
	 * Constructor to create a new node with the given word
	 * @param word the word to store in the node
	 */
	public Node(String word) {
		this.word = word;
		this.left = null;
		this.right = null;
	}
}
