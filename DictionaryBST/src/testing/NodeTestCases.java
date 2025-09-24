package testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import steele.Node;

class NodeTestCases {
	
	@Test
	public void testNodeCreation() {
		Node node = new Node("test");
		assertNotNull(node);
		assertEquals("test", node.word);
		assertNull(node.left);
		assertNull(node.right);
	}
	
	@Test
	public void testNodeLinks() {
		Node parent = new Node("parent");
		Node leftChild = new Node("left");
		Node rightChild = new Node("right");
		
		parent.left = leftChild;
		parent.right = rightChild;
		
		assertEquals("left", parent.left.word);
		assertEquals("right", parent.right.word);
	}
	
	@Test 
	public void testNodeSelfLink() {
		Node node = new Node("self");
		node.left = node;
		node.right = node;
		
		assertEquals("self", node.left.word);
		assertEquals("self", node.right.word);
	}
 
}
