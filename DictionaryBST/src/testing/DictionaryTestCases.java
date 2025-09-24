package testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import steele.Dictionary;

/**
 * Test cases for the Dictionary class
 * @author KevinSteele
 * @version 1.0
 * @since 2025-09-24
 */
class DictionaryTestCases {
	
	/**
	 * Test dictionary creation
	 */
	@Test
	public void testDictionaryCreation() {
		Dictionary dictionary = new Dictionary();
		assertNotNull(dictionary);
	}
	
	/**
	 * Test inserting a word and checking if it exists
	 */
	@Test
	public void testInsetWordandCheckWord() {
		Dictionary dictionary = new Dictionary();
		dictionary.insertWordNode("apple");
		assertTrue(dictionary.checkWord("apple"));
	}
	
	/**
	 * Test inserting multiple words and checking if they exist
	 */
	@Test
	public void testCheckWordNotFound() {
		Dictionary dictionary = new Dictionary();
		dictionary.insertWordNode("banana");
		assertFalse(dictionary.checkWord("apple"));
	}
	
	/**
	 * Test checking a word in an empty dictionary
	 */
	@Test 
	public void testCheckWordEmptyDictionary() {
		Dictionary dictionary = new Dictionary();
		assertFalse(dictionary.checkWord("apple"));
	}
	
	/**
	 * Test inserting duplicate words
	 */
	@Test
	public void testToString() {
		String result = "apple\nbanana\ncherry\n";
		Dictionary dictionary = new Dictionary();
		dictionary.insertWordNode("banana");
		dictionary.insertWordNode("apple");
		dictionary.insertWordNode("cherry");
		
		assertEquals(result, dictionary.toString());
	}
	
	/**
	 * Test clearing the dictionary
	 */
	@Test
	public void testClear() {
		Dictionary dictionary = new Dictionary();
		dictionary.insertWordNode("banana");
		dictionary.insertWordNode("apple");
		dictionary.insertWordNode("cherry");
		dictionary.clear();
		assertEquals("", dictionary.toString());
	}

}
