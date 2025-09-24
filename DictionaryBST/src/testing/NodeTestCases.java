package testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import steele.Node;

/**
 * Test cases for the Node class
 * @author KevinSteele
 * @version 1.0
 * @since 2025-09-24
 */
class NodeTestCases {
	/**
	 * Test node creation
	 */
	@Test
	public void testNodeCreation() {
		Node node = new Node("test");
		assertNotNull(node);
		assertEquals("test", node.word);
		assertNull(node.left);
		assertNull(node.right);
	}
	/**
	 * Test linking nodes
	 */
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
	/**
	 * Test self-referential links
	 */
	@Test 
	public void testNodeSelfLink() {
		Node node = new Node("self");
		node.left = node;
		node.right = node;
		
		assertEquals("self", node.left.word);
		assertEquals("self", node.right.word);
	}
 
}
