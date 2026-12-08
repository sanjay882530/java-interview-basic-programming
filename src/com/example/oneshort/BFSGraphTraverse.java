package com.example.oneshort;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

import java.util.*;

public class BFSGraphTraverse {

	public static void main(String[] args) {

		List<List<Integer>> graphList = List.of(List.of(0, 1), List.of(0, 2), List.of(1, 3), List.of(1, 4));

		int V = 5;

		List<List<Integer>> adj = new ArrayList<>();

		for (int i = 0; i < V; i++) {
			adj.add(new ArrayList<>());
		}

		for (List<Integer> edge : graphList) {
			int u = edge.get(0);
			int v = edge.get(1);
			adj.get(u).add(v);
			adj.get(v).add(u);
		}

		Queue<Integer> que = new ArrayDeque<>();

		boolean[] visited = new boolean[V];
		que.add(0);
		visited[0] = true;

		while (!que.isEmpty()) {

			int node = que.poll();

			System.out.print(node + " ");

			for (int neibhour : adj.get(node)) {
				if (!visited[neibhour]) {
					visited[neibhour] = true;
					que.add(neibhour);
				}
			}
		}

	}
}
