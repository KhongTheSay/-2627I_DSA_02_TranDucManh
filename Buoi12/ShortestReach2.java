
import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

class Result {

    /*
     * Complete the 'shortestReach' function below.
     *
     * The function is expected to return an INTEGER_ARRAY.
     * The function accepts following parameters:
     *  1. INTEGER n
     *  2. 2D_INTEGER_ARRAY edges
     *  3. INTEGER s
     */

    static class Edge {
            int to, weight;
            Edge(int to, int weight) {
                this.to = to;
                this.weight = weight;
            }
        }

        static class Node implements Comparable<Node> {
            int vertex, dist;
            Node(int vertex, int dist) {
                this.vertex = vertex;
                this.dist = dist;
            }
            @Override
            public int compareTo(Node other) {
                return Integer.compare(this.dist, other.dist);
            }
        }

        public static List<Integer> shortestReach(int n, List<List<Integer>> edges, int s) {
            List<List<Edge>> adj = new ArrayList<>();
            for (int i = 0; i <= n; i++) {
                adj.add(new ArrayList<>());
            }
            for (List<Integer> e : edges) {
                int u = e.get(0);
                int v = e.get(1);
                int w = e.get(2);
                adj.get(u).add(new Edge(v, w));
                adj.get(v).add(new Edge(u, w));
            }

            int[] dist = new int[n + 1];
            Arrays.fill(dist, Integer.MAX_VALUE);
            boolean[] visited = new boolean[n + 1];

            PriorityQueue<Node> pq = new PriorityQueue<>();
            dist[s] = 0;
            pq.add(new Node(s, 0));

            while (!pq.isEmpty()) {
                Node cur = pq.poll();
                int u = cur.vertex;

                if (visited[u]) continue;
                visited[u] = true;

                for (Edge edge : adj.get(u)) {
                    int v = edge.to;
                    int w = edge.weight;
                    if (!visited[v] && dist[u] + w < dist[v]) {
                        dist[v] = dist[u] + w;
                        pq.add(new Node(v, dist[v]));
                    }
                }
            }

            List<Integer> result = new ArrayList<>();
            for (int i = 1; i <= n; i++) {
                if (i == s) continue;
                result.add(dist[i] == Integer.MAX_VALUE ? -1 : dist[i]);
            }
            return result;
        }

}

class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int t = Integer.parseInt(bufferedReader.readLine().trim());

        for (int tItr = 0; tItr < t; tItr++) {
            String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

            int n = Integer.parseInt(firstMultipleInput[0]);

            int m = Integer.parseInt(firstMultipleInput[1]);

            List<List<Integer>> edges = new ArrayList<>();

            for (int i = 0; i < m; i++) {
                String[] edgesRowTempItems = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

                List<Integer> edgesRowItems = new ArrayList<>();

                for (int j = 0; j < 3; j++) {
                    int edgesItem = Integer.parseInt(edgesRowTempItems[j]);
                    edgesRowItems.add(edgesItem);
                }

                edges.add(edgesRowItems);
            }

            int s = Integer.parseInt(bufferedReader.readLine().trim());

            List<Integer> result = Result.shortestReach(n, edges, s);

            for (int i = 0; i < result.size(); i++) {
                bufferedWriter.write(String.valueOf(result.get(i)));

                if (i != result.size() - 1) {
                    bufferedWriter.write(" ");
                }
            }

            bufferedWriter.newLine();
        }

        bufferedReader.close();
        bufferedWriter.close();
    }
}