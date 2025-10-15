package com.guna.practise.graph;

import java.util.ArrayList;
import java.util.List;

public class AdjMatrixGraph {

	private int vertices;

	private int[][] adj;

	private boolean isDirected;

	public AdjMatrixGraph(int vertices, boolean isDirected) {
		if (vertices < 0) {
			throw new IllegalArgumentException("n must be >= 0");
		}
		this.vertices = vertices;
		this.isDirected = isDirected;
		this.adj = new int[vertices + 1][vertices + 1];
	}

	private void checkAdj(int vertex) {
		if (vertex < 0 || vertex >= this.vertices) {
			throw new IndexOutOfBoundsException("Vertex " + vertex + " is out of range");
		}
	}

	public void addAdj(int v, int u) {
		checkAdj(u);
		checkAdj(v);
		this.adj[v][u] = 1;
		if (!this.isDirected) {
			this.adj[u][v] = 1;
		}
	}

	public void removeEdge(int v, int u) {
		checkAdj(u);
		checkAdj(v);
		this.adj[v][u] = 0;
		if (!this.isDirected) {
			this.adj[u][v] = 0;
		}
	}

	public boolean hasEdge(int v, int u) {
		checkAdj(u);
		checkAdj(v);
		return this.adj[v][u] != 0;
	}

	public List<Integer> neighbors(int u) {
		checkAdj(u);
		List<Integer> neighbors = new ArrayList<>();
		for (int v = 0; v <= this.vertices; v++) {
			if (this.adj[u][v] == 1) {
				neighbors.add(v);
			}
		}
		return neighbors;
	}

	public int degree(int u) {
		checkAdj(u);
		int count = 0;
		for (int v = 0; v <= this.vertices; v++)
			if (this.adj[u][v] == 1) {
				count++;
			}
		return count;
	}

}
