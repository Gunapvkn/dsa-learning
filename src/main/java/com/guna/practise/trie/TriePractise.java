package com.guna.practise.trie;

public class TriePractise {

	private static TrieOperations trieOperations = new TrieOperations();

	public static void main(String[] args) {
		TrieNode root = new TrieNode();
		trieOperations.insert(root, "guna");
		trieOperations.insert(root, "gone");
		trieOperations.insert(root, "gore");
		trieOperations.insert(root, "gors");
		System.out.println(trieOperations.search(root, "guna"));
		System.out.println(trieOperations.search(root, "guns"));
		trieOperations.insert(root, "guns");
		System.out.println(trieOperations.search(root, "guns"));
		trieOperations.insert(root, "gunasekaran");
		System.out.println(trieOperations.isPrefix(root, "gunas"));
		System.out.println(trieOperations.isPrefix(root, "gunasa"));
	}
}
