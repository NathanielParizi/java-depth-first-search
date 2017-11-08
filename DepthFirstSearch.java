import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class DepthFirstSearch {
    static final class Node {
        final int value;
        final Node left;
        final Node right;

        Node(int value, Node left, Node right) {
            this.value = value;
            this.left = left;
            this.right = right;
        }
    }

    enum Order { PREORDER, INORDER, POSTORDER }

    static List<Integer> traverse(Node root, Order order) {
        List<Integer> result = new ArrayList<>();
        visit(root, order, result);
        return result;
    }

    private static void visit(Node node, Order order, List<Integer> result) {
        if (node == null) return;
        if (order == Order.PREORDER) result.add(node.value);
        visit(node.left, order, result);
        if (order == Order.INORDER) result.add(node.value);
        visit(node.right, order, result);
        if (order == Order.POSTORDER) result.add(node.value);
    }

    // nextNeighbor remembers where to resume after returning from a child.
    static List<Integer> graphDfs(int[][] neighbors, int start) {
        boolean[] seen = new boolean[neighbors.length];
        int[] nextNeighbor = new int[neighbors.length];
        List<Integer> result = new ArrayList<>();
        Deque<Integer> path = new ArrayDeque<>();
        path.push(start);
        seen[start] = true;
        result.add(start);
        while (!path.isEmpty()) {
            int vertex = path.peek();
            if (nextNeighbor[vertex] == neighbors[vertex].length) {
                path.pop();
                continue;
            }
            int child = neighbors[vertex][nextNeighbor[vertex]++];
            if (!seen[child]) {
                seen[child] = true;
                result.add(child);
                path.push(child);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Node root = new Node(2, new Node(1, null, null), new Node(3, null, null));
        for (Order order : Order.values()) {
            System.out.println(order + " " + traverse(root, order));
        }
        int[][] graph = {{1, 2}, {3}, {}, {0, 2}};
        System.out.println("GRAPH " + graphDfs(graph, 0));
    }
}
