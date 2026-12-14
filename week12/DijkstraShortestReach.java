import java.io.*;
import java.util.*;

class DijkstraShortestReach {
    private static final int INF = Integer.MAX_VALUE;

    private static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0;
        private int len = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int readByte() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) {
                    return -1;
                }
            }
            return buffer[ptr++];
        }

        int nextInt() throws IOException {
            int c;
            do {
                c = readByte();
            } while (c <= ' ' && c != -1);

            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = readByte();
            }

            int val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = readByte();
            }
            return val * sign;
        }
    }

    public static int[] shortestReach(int n, int[][] graph, int s) {
        int[] dist = new int[n + 1];
        boolean[] visited = new boolean[n + 1];
        Arrays.fill(dist, INF);
        dist[s] = 0;

        for (int i = 0; i < n; i++) {
            int u = -1;
            int minDist = INF;
            for (int v = 1; v <= n; v++) {
                if (!visited[v] && dist[v] < minDist) {
                    minDist = dist[v];
                    u = v;
                }
            }
            if (u == -1) {
                break;
            }
            visited[u] = true;

            int[] row = graph[u];
            for (int v = 1; v <= n; v++) {
                if (!visited[v] && row[v] != INF) {
                    int nextDist = dist[u] + row[v];
                    if (nextDist < dist[v]) {
                        dist[v] = nextDist;
                    }
                }
            }
        }

        int[] result = new int[n - 1];
        int idx = 0;
        for (int v = 1; v <= n; v++) {
            if (v == s) {
                continue;
            }
            result[idx++] = (dist[v] == INF) ? -1 : dist[v];
        }
        return result;
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        String outputPath = System.getenv("OUTPUT_PATH");
        BufferedWriter out = (outputPath != null)
            ? new BufferedWriter(new FileWriter(outputPath))
            : new BufferedWriter(new OutputStreamWriter(System.out));

        int t = fs.nextInt();
        StringBuilder sb = new StringBuilder();

        for (int tc = 0; tc < t; tc++) {
            int n = fs.nextInt();
            int m = fs.nextInt();

            int[][] graph = new int[n + 1][n + 1];
            for (int i = 1; i <= n; i++) {
                Arrays.fill(graph[i], INF);
            }

            for (int i = 0; i < m; i++) {
                int u = fs.nextInt();
                int v = fs.nextInt();
                int w = fs.nextInt();
                if (u != v && w < graph[u][v]) {
                    graph[u][v] = w;
                    graph[v][u] = w;
                }
            }

            int s = fs.nextInt();
            int[] res = shortestReach(n, graph, s);

            for (int i = 0; i < res.length; i++) {
                if (i > 0) {
                    sb.append(' ');
                }
                sb.append(res[i]);
            }
            sb.append('\n');
        }

        out.write(sb.toString());
        out.flush();
        if (outputPath != null) {
            out.close();
        }
    }
}