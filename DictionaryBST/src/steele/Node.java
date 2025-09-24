package steele;

public class Node {
	public String word;
	public Node left;
	public Node right;
	
	public Node(String word) {
		this.word = word;
		this.left = null;
		this.right = null;
	}
}
