package steele;


/**
 * Dictionary class implementing a binary search tree for storing words
 * @author KevinSteele
 * @version 1.0
 * @since 2025-09-24
 */
public class Dictionary {
	private Node root; // root node of the binary search tree
	
	/**
	 * Constructor to create an empty dictionary
	 */
	public Dictionary() {
		this.root = null;
	
	}
	
	/**
	 * Insert a word into the dictionary
	 * @param word the word to insert
	 */
	public void insertWordNode(String word) {
		if(root == null) {
			root = new Node(word);
		} else {
			Node trav = root;
			while(true) {
				if(trav.word.compareTo(word) > 0) {
					if(trav.left == null) {
						trav.left = new Node(word);
						return;
						} else {
						trav = trav.left;
					}
				} else if(trav.word.compareTo(word) < 0) {
					if(trav.right == null) {
						trav.right = new Node(word);
						return;
					} else {
						trav = trav.right;
					}
				} else {
					return;
				}
			}
		}
	}
	
	/**
	 * Check if a word exists in the dictionary
	 * @param word the word to check
	 * @return true if the word exists, false otherwise
	 */
	public boolean checkWord(String word) {
		if(root == null) {
			return false;
		} else {
			Node trav = root;
			while(true) {
				String w = trav.word.toLowerCase();
				word = word.toLowerCase();
				if(w.compareTo(word) > 0) {
					if(trav.left == null) {
						return false;
						} else {
						trav = trav.left;
					}
				} else if(w.compareTo(word) < 0) {
					if(trav.right == null) {
						return false;
					} else {
						trav = trav.right;
					}
				} else {
					return true;
				}
			}
		}
		
	}
	
	/**
	 * Clear the dictionary
	 */
	public void clear() {
		root = null;
	}
	
	/**
	 * Return a string representation of the dictionary
	 * @return a string with all words in the dictionary in alphabetical order
	 */
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		toStringHelper(root, sb);
		return sb.toString();
	}
	
	/**
	 * Helper method for in-order traversal of the binary search tree
	 * @param node the current node
	 * @param sb the StringBuilder to append words to
	 */
	public void toStringHelper(Node node, StringBuilder sb) {
		if(node != null) {
			toStringHelper(node.left, sb);
			sb.append(node.word).append("\n");
			toStringHelper(node.right, sb);
		}
	}
}
