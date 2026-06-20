import java.util.*;

class MetroEdge {
    int to;
    int fare;
    int time;

    MetroEdge(int to, int fare, int time) {
        this.to = to;
        this.fare = fare;
        this.time = time;
    }
}

class NodeDist {
    int node;
    int fare;
    int time;

    NodeDist(int node, int fare, int time) {
        this.node = node;
        this.fare = fare;
        this.time = time;
    }
}

public class MetroDijkstra {

    static void dijkstraMultiCriteria(int n, List<List<MetroEdge>> adj, int source) {

        int[][] dist = new int[n][2];
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            dist[i][0] = Integer.MAX_VALUE; // Fare
            dist[i][1] = Integer.MAX_VALUE; // Time
            parent[i] = -1;
        }

        dist[source][0] = 0;
        dist[source][1] = 0;

        PriorityQueue<NodeDist> pq = new PriorityQueue<>((a, b) -> {
            if (a.fare != b.fare)
                return Integer.compare(a.fare, b.fare);
            return Integer.compare(a.time, b.time);
        });

        pq.offer(new NodeDist(source, 0, 0));

        while (!pq.isEmpty()) {

            NodeDist cur = pq.poll();
            int u = cur.node;

            if (cur.fare > dist[u][0] ||
               (cur.fare == dist[u][0] && cur.time > dist[u][1]))
                continue;

            for (MetroEdge e : adj.get(u)) {

                int newFare = dist[u][0] + e.fare;
                int newTime = dist[u][1] + e.time;

                if (newFare < dist[e.to][0] ||
                   (newFare == dist[e.to][0] &&
                    newTime < dist[e.to][1])) {

                    dist[e.to][0] = newFare;
                    dist[e.to][1] = newTime;
                    parent[e.to] = u;

                    pq.offer(new NodeDist(e.to, newFare, newTime));
                }
            }
        }

        String[] station = {
                "ALD", "AVN", "CMR",
                "GTM", "MGR", "TNB", "WMN"
        };

        System.out.println("Minimum Fare and Time from ALD");

        for (int i = 0; i < n; i++) {
            System.out.println(station[i] +
                    " -> Fare = ₹" + dist[i][0] +
                    ", Time = " + dist[i][1] + " min");
        }

        // Print path to WMN
        System.out.print("\nPath to WMN: ");
        printPath(parent, 6, station);
    }

    static void printPath(int[] parent, int v, String[] station) {
        if (v == -1)
            return;

        printPath(parent, parent[v], station);
        System.out.print(station[v] + " ");
    }

    public static void main(String[] args) {

        int n = 7;

        List<List<MetroEdge>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++)
            adj.add(new ArrayList<>());

        // Undirected Metro Graph
        addEdge(adj,0,1,10,5);   // ALD-AVN
        addEdge(adj,0,2,8,7);    // ALD-CMR
        addEdge(adj,1,3,12,4);   // AVN-GTM
        addEdge(adj,2,3,5,3);    // CMR-GTM
        addEdge(adj,2,4,6,2);    // CMR-MGR
        addEdge(adj,3,5,15,6);   // GTM-TNB
        addEdge(adj,4,5,10,5);   // MGR-TNB
        addEdge(adj,4,6,12,4);   // MGR-WMN
        addEdge(adj,5,6,8,3);    // TNB-WMN
        addEdge(adj,3,6,25,9);   // GTM-WMN

        dijkstraMultiCriteria(n, adj, 0);
    }

    static void addEdge(List<List<MetroEdge>> adj,
                        int u, int v, int fare, int time) {

        adj.get(u).add(new MetroEdge(v, fare, time));
        adj.get(v).add(new MetroEdge(u, fare, time));
    }
}