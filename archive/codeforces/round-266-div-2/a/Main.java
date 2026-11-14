import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Random;
import java.util.StringTokenizer;

public class Main {
    static final boolean MULTITEST = false;

    static void solve() {
        int numRides = in.nextInt();
        int numRidesPerMulti = in.nextInt();
        int priceSingle = in.nextInt();
        int priceMulti = in.nextInt();
        if (priceSingle * numRidesPerMulti <= priceMulti) {
            out.println(numRides * priceSingle);
        } else {
            int numMulti = numRides / numRidesPerMulti;
            int numSingle = numRides % numRidesPerMulti;
            int ans = numMulti * priceMulti + numSingle * priceSingle;
            ans = Math.min(ans, (numMulti + 1) * priceMulti);
            out.println(ans);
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

    static void stressTest() {
        for (int tt = 0; tt < 1000; tt++) {
            System.err.println("Test #" + tt);
            long n = random.nextInt(500000) + 1;
        }
        System.err.println("AC!");
    }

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
