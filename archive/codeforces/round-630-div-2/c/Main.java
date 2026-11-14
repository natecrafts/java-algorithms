import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import java.util.StringTokenizer;
import java.util.TreeMap;

public class Main {
    static final boolean MULTITEST = true;

    static void solve() {
        int n = in.nextInt();
        int k = in.nextInt();
        String s = in.next();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = s.charAt(i) - 'a';
        }
        DSU dsu = new DSU(n);
        for (int i = 0; i < n; i++) {
            dsu.merge(i, i % k);
        }
        for (int i = 0; i < n / 2; i++) {
            dsu.merge(i, n - i - 1);
        }
        TreeMap<Integer, ArrayList<Integer>> groups = new TreeMap<>();
        for (int i = 0; i < n; i++) {
            int t = dsu.find(i);
            if (!groups.containsKey(t)) {
                groups.put(t, new ArrayList<>());
            }
            groups.get(t).add(i);
        }
        int ans = 0;
        for (Map.Entry<Integer, ArrayList<Integer>> e : groups.entrySet()) {
            int[] cnt = new int[26];
            ArrayList<Integer> ids = e.getValue();
            for (int id : ids) {
                int c = a[id];
                cnt[c]++;
            }
            int mx = 0;
            for (int c = 0; c < 26; c++) {
                mx = Math.max(mx, cnt[c]);
            }
            ans += ids.size() - mx;
        }
        out.println(ans);
    }

    static class DSU {
        int[] p;
        int[] d;

        DSU(int n) {
            p = new int[n];
            d = new int[n];
            for (int i = 0; i < n; i++) {
                p[i] = i;
            }
        }

        int find(int u) {
            while (u != p[u]) u = p[u];
            return u;
        }

        boolean merge(int u, int v) {
            u = find(u);
            v = find(v);
            if (u == v) {
                return false;
            }
            if (d[u] < d[v]) {
                p[u] = v;
            } else if (d[u] > d[v]) {
                p[v] = u;
            } else {
                p[u] = v;
                d[v]++;
            }
            return true;
        }
    }

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("stress")) {
            stressTest();
            return;
        } else {
            int t = 1;
            if (MULTITEST) {
                t = in.nextInt();
            }
            while (t-- > 0) {
                solve();
            }
        }
        out.close();
    }

    static void stressTest() {}

    static InputReader in = new InputReader(System.in);
    static PrintWriter out = new PrintWriter(System.out);
    static Random random = new Random(58);

    static class InputReader {
        private final BufferedReader reader;
        private StringTokenizer tokenizer;

        public InputReader(InputStream inputStream) {
            reader = new BufferedReader(new InputStreamReader(inputStream), 32768);
            tokenizer = new StringTokenizer("");
        }

        public boolean hasNext() {
            while (!tokenizer.hasMoreTokens()) {
                String line = null;
                try {
                    line = reader.readLine();
                } catch (IOException e) {
                    e.printStackTrace();
                    System.exit(1);
                }
                if (line == null) {
                    return false;
                }
                tokenizer = new StringTokenizer(line);
            }
            return true;
        }

        public String next() {
            if (!hasNext()) {
                throw new RuntimeException();
            }
            return tokenizer.nextToken();
        }

        public int nextInt() {
            return Integer.parseInt(next());
        }

        public long nextLong() {
            return Long.parseLong(next());
        }

        public double nextDouble() {
            return Double.parseDouble(next());
        }
    }
}
