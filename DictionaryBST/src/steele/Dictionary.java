package steele;



public class Dictionary {
	private Node root;
	
	public Dictionary() {
		this.root = null;
	
	}
	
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
	
	public void clear() {
		root = null;
	}
	
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		toStringHelper(root, sb);
		return sb.toString();
	}
	
	public void toStringHelper(Node node, StringBuilder sb) {
		if(node != null) {
			toStringHelper(node.left, sb);
			sb.append(node.word).append("\n");
			toStringHelper(node.right, sb);
		}
	}
}
