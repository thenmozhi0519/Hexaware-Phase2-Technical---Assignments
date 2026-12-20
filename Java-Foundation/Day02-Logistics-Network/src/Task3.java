import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Task3 {

    static String[] hubs = {"DEL", "MUM", "BLR", "CHE", "HYD", "KOL", "PUN", "AHM", "JAI", "LKO"};
    static ArrayList<ArrayList<Integer>> graph = new ArrayList<ArrayList<Integer>>();

    static int indexOf(String name) {
        for (int i = 0; i < hubs.length; i++) {
            if (hubs[i].equals(name)) {
                return i;
            }
        }
        return -1;
    }

    static void addRoute(String a, String b) {
        int x = indexOf(a);
        int y = indexOf(b);
        graph.get(x).add(y);
        graph.get(y).add(x);
    }

    static void shortestRoute(String from, String to) {
        int start = indexOf(from);
        int end = indexOf(to);

        boolean[] visited = new boolean[hubs.length];
        int[] parent = new int[hubs.length];
        for (int i = 0; i < parent.length; i++) {
            parent[i] = -1;
        }

        Queue<Integer> queue = new LinkedList<Integer>();
        queue.add(start);
        visited[start] = true;

        while (!queue.isEmpty()) {
            int current = queue.remove();
            if (current == end) {
                break;
            }
            for (int i = 0; i < graph.get(current).size(); i++) {
                int next = graph.get(current).get(i);
                if (!visited[next]) {
                    visited[next] = true;
                    parent[next] = current;
                    queue.add(next);
                }
            }
        }

        if (!visited[end]) {
            System.out.println(from + " to " + to + " : no route");
            return;
        }

        String path = "";
        int hops = 0;
        int node = end;
        while (node != -1) {
            if (path.equals("")) {
                path = hubs[node];
            } else {
                path = hubs[node] + " -> " + path;
            }
            if (parent[node] != -1) {
                hops++;
            }
            node = parent[node];
        }
        System.out.println(from + " to " + to + " : " + path + "   (" + hops + " hops)");
    }

    static void dfs(int node, boolean[] visited) {
        visited[node] = true;
        System.out.print(hubs[node] + " ");
        for (int i = 0; i < graph.get(node).size(); i++) {
            int next = graph.get(node).get(i);
            if (!visited[next]) {
                dfs(next, visited);
            }
        }
    }

    public static void main(String[] args) {

        for (int i = 0; i < hubs.length; i++) {
            graph.add(new ArrayList<Integer>());
        }

        addRoute("DEL", "JAI");
        addRoute("DEL", "LKO");
        addRoute("DEL", "AHM");
        addRoute("JAI", "AHM");
        addRoute("LKO", "KOL");
        addRoute("AHM", "MUM");
        addRoute("MUM", "PUN");
        addRoute("PUN", "BLR");
        addRoute("PUN", "HYD");
        addRoute("BLR", "CHE");
        addRoute("BLR", "HYD");
        addRoute("HYD", "KOL");
        addRoute("CHE", "KOL");

        System.out.println("=== Adjacency list ===");
        for (int i = 0; i < hubs.length; i++) {
            System.out.print(hubs[i] + " : ");
            for (int j = 0; j < graph.get(i).size(); j++) {
                System.out.print(hubs[graph.get(i).get(j)] + " ");
            }
            System.out.println();
        }
        System.out.println();

        System.out.println("=== BFS: fewest hops ===");
        shortestRoute("DEL", "CHE");
        shortestRoute("JAI", "BLR");
        shortestRoute("MUM", "KOL");
        System.out.println();

        System.out.println("=== DFS: hubs reachable from central depot (DEL) ===");
        boolean[] visited = new boolean[hubs.length];
        dfs(indexOf("DEL"), visited);
        System.out.println();
    }
}
