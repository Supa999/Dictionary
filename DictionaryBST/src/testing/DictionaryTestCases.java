package testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import steele.Dictionary;

class DictionaryTestCases {
	
	@Test
	public void testDictionaryCreation() {
		Dictionary dictionary = new Dictionary();
		assertNotNull(dictionary);
	}
	
	@Test
	public void testInsetWordandCheckWord() {
		Dictionary dictionary = new Dictionary();
		dictionary.insertWordNode("apple");
		assertTrue(dictionary.checkWord("apple"));
	}
	
	@Test
	public void testCheckWordNotFound() {
		Dictionary dictionary = new Dictionary();
		dictionary.insertWordNode("banana");
		assertFalse(dictionary.checkWord("apple"));
	}
	
	@Test 
	public void testCheckWordEmptyDictionary() {
		Dictionary dictionary = new Dictionary();
		assertFalse(dictionary.checkWord("apple"));
	}
	
	@Test
	public void testToString() {
		String result = "apple\nbanana\ncherry\n";
		Dictionary dictionary = new Dictionary();
		dictionary.insertWordNode("banana");
		dictionary.insertWordNode("apple");
		dictionary.insertWordNode("cherry");
		
		assertEquals(result, dictionary.toString());
	}
	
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
