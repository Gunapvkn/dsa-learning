package com.guna.practise.trie;

public class TrieOperations {

	public boolean insert(TrieNode root, String key) {

		if (key == null || key.trim() == "") {
			return false;
		}

		if (root == null) {
			root = new TrieNode();
		}

		TrieNode curr = root;

		for (char ch : key.toCharArray()) {
			if (curr.children[ch - 'a'] == null) {
				curr.children[ch - 'a'] = new TrieNode();
			}
			curr = curr.children[ch - 'a'];
		}
		curr.isEndOfWord = true;
		return true;
	}

	public boolean search(TrieNode root, String key) {
		TrieNode curr = root;
		if (root == null || key == null || key.trim() == "") {
			return false;
		}
		for (char ch : key.toCharArray()) {
			if (curr.children[ch - 'a'] == null) {
				return false;
			}
			curr = curr.children[ch - 'a'];
		}
		return curr.isEndOfWord;
	}

	public boolean isPrefix(TrieNode root, String key) {
		TrieNode curr = root;
		if (root == null || key == null || key.trim() == "") {
			return false;
		}
		for (char ch : key.toCharArray()) {
			if (curr.children[ch - 'a'] == null) {
				return false;
			}
			curr = curr.children[ch - 'a'];
		}
		return true;
	}

}
