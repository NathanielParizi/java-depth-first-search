# Depth-first search in Java

DFS follows a branch until it runs out of unvisited children, then returns to the most recent branch with work left.

## Recursive binary-tree traversal

All three orders explore the left subtree before the right. The difference is when they record the current node.

| Order | When to record the node | Example use |
| --- | --- | --- |
| Preorder | Before either subtree | List parents before descendants |
| Inorder | Between the two subtrees | Read binary search tree keys in sorted order |
| Postorder | After both subtrees | Process children before their parent |

Each traversal takes **O(n) time** for n nodes, **O(h) auxiliary space** for the recursive call stack at tree height h, and **O(n) output space**. A skewed tree can have h = n.

## Iterative graph traversal

The graph uses adjacency lists indexed by vertex ID. Supply a valid start ID and neighbors in the order you want to explore them. An explicit stack holds the active path. A cursor for each vertex remembers the next neighbor to inspect after a child finishes. Marking vertices on discovery handles cycles and repeated edges.

The example follows 0 → 1 → 3. At 3, it skips the edge back to 0 and discovers 2. Only vertices reachable from the start appear in the result.

For V vertices and E edges, worst-case time is **O(V + E)** and auxiliary space is **O(V)**. The output uses **O(R)** space for R reachable vertices.

## Run

```sh
javac DepthFirstSearch.java
java DepthFirstSearch
```

Expected output

```text
PREORDER [2, 1, 3]
INORDER [1, 2, 3]
POSTORDER [1, 3, 2]
GRAPH [0, 1, 3, 2]
```
