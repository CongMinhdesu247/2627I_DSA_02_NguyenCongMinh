import java.io.*;
import java.util.*;

class Cost implements Comparable<Cost> {
    public int r, v;

    public Cost(int cost, int vertex) {
        r = cost;
        v = vertex;
    }

    @Override
    public int compareTo(Cost c) {
        if (r < c.r) return -1;
        if (r > c.r) return 1;
        if (v < c.v) return -1;
        if (v > c.v) return 1;
        return 0;
    }
}

class Result {

    /*
     * Complete the 'prims' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts following parameters:
     *  1. INTEGER n
     *  2. 2D_INTEGER_ARRAY edges
     *  3. INTEGER start
     */

    public static int prims(int n, List<List<Integer>> edges, int start) {
        List<List<Cost>> adj = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (List<Integer> edge : edges) {
            int u = edge.get(0);
            int v = edge.get(1);
            int w = edge.get(2);
            adj.get(u).add(new Cost(w, v));
            adj.get(v).add(new Cost(w, u));
        }

        boolean[] visited = new boolean[n + 1];
        PriorityQueue<Cost> pq = new PriorityQueue<>();
        pq.add(new Cost(0, start));

        int totalWeight = 0;
        int visitedCount = 0;

        while (!pq.isEmpty() && visitedCount < n) {
            Cost curr = pq.poll();
            int u = curr.v;

            if (visited[u]) {
                continue;
            }

            visited[u] = true;
            visitedCount++;
            totalWeight += curr.r;

            for (Cost next : adj.get(u)) {
                if (!visited[next.v]) {
                    pq.add(next);
                }
            }
        }

        return totalWeight;
    }
}

class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        String outputPath = System.getenv("OUTPUT_PATH");
        BufferedWriter bufferedWriter = (outputPath != null)
            ? new BufferedWriter(new FileWriter(outputPath))
            : new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(bufferedReader.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        List<List<Integer>> edges = new ArrayList<>(m);
        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(bufferedReader.readLine());
            List<Integer> edge = new ArrayList<>(3);
            edge.add(Integer.parseInt(st.nextToken()));
            edge.add(Integer.parseInt(st.nextToken()));
            edge.add(Integer.parseInt(st.nextToken()));
            edges.add(edge);
        }

        int start = Integer.parseInt(bufferedReader.readLine().trim());

        int result = Result.prims(n, edges, start);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.flush();
        if (outputPath != null) {
            bufferedWriter.close();
        }
    }
}