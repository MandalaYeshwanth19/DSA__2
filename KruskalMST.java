import java.util.*;

class Edge implements Comparable<Edge> {
    String src, dest;
    int weight;

    Edge(String src, String dest, int weight) {
        this.src = src;
        this.dest = dest;
        this.weight = weight;
    }

    public int compareTo(Edge other) {
        return this.weight - other.weight;
    }
}

public class KruskalMST {

    static Map<String, String> parent = new HashMap<>();

    // Find operation
    static String find(String node) {
        if (!parent.get(node).equals(node))
            parent.put(node, find(parent.get(node)));
        return parent.get(node);
    }

    // Union operation
    static void union(String a, String b) {
        String rootA = find(a);
        String rootB = find(b);
        parent.put(rootA, rootB);
    }

    public static void main(String[] args) {

        String[] stations = {
            "DEL", "BPL", "MUM",
            "NGP", "HYD", "CHN"
        };

        // Initialize parent
        for (String s : stations)
            parent.put(s, s);

        List<Edge> edges = new ArrayList<>();

        edges.add(new Edge("DEL", "BPL", 700));
        edges.add(new Edge("DEL", "MUM", 1400));
        edges.add(new Edge("BPL", "MUM", 800));
        edges.add(new Edge("BPL", "NGP", 350));
        edges.add(new Edge("MUM", "NGP", 850));
        edges.add(new Edge("NGP", "HYD", 500));
        edges.add(new Edge("NGP", "CHN", 1100));
        edges.add(new Edge("HYD", "CHN", 600));

        // Sort edges by weight
        Collections.sort(edges);

        int totalCost = 0;

        System.out.println("Edges in the Minimum Spanning Tree:");

        for (Edge e : edges) {

            if (!find(e.src).equals(find(e.dest))) {
                union(e.src, e.dest);

                System.out.println(
                        e.src + " - " + e.dest +
                        " : " + e.weight + " km");

                totalCost += e.weight;
            }
        }

        System.out.println("\nTotal MST Cost = " + totalCost + " km");
    }
}