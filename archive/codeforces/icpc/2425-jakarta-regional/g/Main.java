import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class Main {
    static class Solver {
        InputReader in;
        OutputWriter out;

        Solver(InputStream inStream, OutputStream outStream) {
            this.in = new InputReader(inStream);
            this.out = new OutputWriter(outStream);
        }

        final int D = 4;
        final int[] dr = {0, 1, 0, -1};
        final int[] dc = {1, 0, -1, 0};

        int[][] g;
        long[][][] w;

        void solve() {
            int n = in.nextInt();
            int m = in.nextInt();
            int k = in.nextInt();

            g = new int[n][m];
            for (int i = 0; i < n; i++) {
                String row = in.next();
                for (int j = 0; j < m; j++) {
                    g[i][j] = row.charAt(j) - '0';
                }
            }

            int q = in.nextInt();
            int[][] queries = new int[q][4];

            for (int i = 0; i < q; i++) {
                for (int j = 0; j < 4; j++) {
                    queries[i][j] = in.nextInt() - 1;
                }
            }

            w = new long[n][m][D];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    for (int d = 0; d < D; d++) {
                        int a = i + dr[d];
                        int b = j + dc[d];
                        if (a < 0 || a >= n) continue;
                        if (b < 0 || b >= m) continue;

                        w[i][j][d] = 1;
                        for (int c = 0; c < k; c++) {
                            w[i][j][d] *= (g[a][b] - g[i][j]);
                        }
                    }
                }
            }
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < m - 1; j++) {
                    if (!checkCycle(i, j)) {
                        for (int qi = 0; qi < q; qi++) {
                            out.print("INVALID");
                            out.print('\n');
                        }
                        return;
                    }
                }
            }

            // final long INF = (long) 1e8 + 26;
            long[][] dis = new long[n][m];
            boolean[][] vis = new boolean[n][m];

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    dis[i][j] = Long.MAX_VALUE;
                    vis[i][j] = false;
                }
            }

            MinHeap minHeap = new MinHeap();
            minHeap.push(0, 0, 0);
            dis[0][0] = 0;

            while (minHeap.size > 0) {
                int ur = minHeap.rs[0];
                int uc = minHeap.cs[0];
                long uw = minHeap.ws[0];
                minHeap.pop();

                if (vis[ur][uc]) continue;
                vis[ur][uc] = true;

                for (int i = 0; i < D; i++) {
                    int vr = ur + dr[i];
                    int vc = uc + dc[i];
                    long vw = uw + w[ur][uc][i];
                    if (0 <= vr && vr < n && 0 <= vc && vc < m && dis[vr][vc] > vw) {
                        dis[vr][vc] = vw;
                        minHeap.push(vr, vc, vw);
                    }
                }
            }

            for (int i = 0; i < q; i++) {
                int sr = queries[i][0];
                int sc = queries[i][1];
                int tr = queries[i][2];
                int tc = queries[i][3];
                out.print(dis[sr][sc] - dis[tr][tc]);
                out.print('\n');
            }
        }

        boolean checkCycle(int r, int c) {
            long dis = w[r][c][0];
            dis += w[r][c + 1][1];
            dis += w[r + 1][c + 1][2];
            dis += w[r + 1][c][3];
            return dis == 0;
        }

        void run() {
            solve();
            out.close();
        }
    }

    static class MinHeap {
        static final int N = (int) 1e6;
        int size;
        int[] rs;
        int[] cs;
        long[] ws;

        MinHeap() {
            size = 0;
            rs = new int[N];
            cs = new int[N];
            ws = new long[N];
        }

        void push(int r, int c, long w) {
            rs[size] = r;
            cs[size] = c;
            ws[size] = w;
            int i = size;
            int p = (i - 1) / 2;
            size++;
            while (i > 0 && ws[i] < ws[p]) {
                swap(i, p);
                i = p;
                p = (i - 1) / 2;
            }
        }

        void pop() {
            swap(0, size - 1);
            size--;
            heapify(0);
        }

        void swap(int i, int j) {
            int rt = rs[i];
            rs[i] = rs[j];
            rs[j] = rt;
            int ct = cs[i];
            cs[i] = cs[j];
            cs[j] = ct;
            long wt = ws[i];
            ws[i] = ws[j];
            ws[j] = wt;
        }

        void heapify(int i) {
            while (true) {
                int smallest = i;
                int l = i * 2 + 1;
                int r = i * 2 + 2;
                if (l < size && ws[l] < ws[smallest]) {
                    smallest = l;
                }
                if (r < size && ws[r] < ws[smallest]) {
                    smallest = r;
                }
                if (smallest == i) {
                    break;
                }
                swap(i, smallest);
                i = smallest;
            }
        }
    }

    static class InputReader {
        private InputStream stream;
        private byte[] buf = new byte[65536];
        private int curChar;
        private int numChars;

        public InputReader(InputStream stream) {
            this.stream = stream;
        }

        public int get() {
            if (numChars == -1) {
                throw new RuntimeException();
            }
            if (curChar >= numChars) {
                curChar = 0;
                try {
                    numChars = stream.read(buf);
                } catch (IOException e) {
                    throw new RuntimeException();
                }
                if (numChars <= 0) {
                    return -1;
                }
            }
            return buf[curChar++];
        }

        public int peek() {
            if (numChars == -1) {
                return -1;
            }
            if (curChar >= numChars) {
                curChar = 0;
                try {
                    numChars = stream.read(buf);
                } catch (IOException e) {
                    return -1;
                }
                if (numChars <= 0) {
                    return -1;
                }
            }
            return buf[curChar];
        }

        public boolean hasNext() {
            int c = peek();
            while (c != -1 && isWhitespace(c)) {
                get();
                c = peek();
            }
            return c != -1;
        }

        public String next() {
            int c = get();
            while (isWhitespace(c)) {
                c = get();
            }
            StringBuilder res = new StringBuilder();
            do {
                if (Character.isValidCodePoint(c)) {
                    res.appendCodePoint(c);
                }
                c = get();
            } while (!isWhitespace(c));
            return res.toString();
        }

        public int nextInt() {
            int c = get();
            while (isWhitespace(c)) {
                c = get();
            }
            int sgn = 1;
            if (c == '-') {
                sgn = -1;
                c = get();
            }
            int res = 0;
            do {
                if (c < '0' || c > '9') {
                    throw new RuntimeException();
                }
                res *= 10;
                res += c - '0';
                c = get();
            } while (!isWhitespace(c));
            return res * sgn;
        }

        public long nextLong() {
            int c = get();
            while (isWhitespace(c)) {
                c = get();
            }
            int sgn = 1;
            if (c == '-') {
                sgn = -1;
                c = get();
            }
            long res = 0;
            do {
                if (c < '0' || c > '9') {
                    throw new RuntimeException();
                }
                res *= 10;
                res += c - '0';
                c = get();
            } while (!isWhitespace(c));
            return res * sgn;
        }

        public double readDouble() {
            int c = get();
            while (isWhitespace(c)) {
                c = get();
            }
            int sgn = 1;
            if (c == '-') {
                sgn = -1;
                c = get();
            }
            double res = 0;
            while (!isWhitespace(c) && c != '.') {
                if (c == 'e' || c == 'E') {
                    return res * Math.pow(10, nextInt());
                }
                if (c < '0' || c > '9') {
                    throw new RuntimeException();
                }
                res *= 10;
                res += c - '0';
                c = get();
            }
            if (c == '.') {
                c = get();
                double m = 1;
                while (!isWhitespace(c)) {
                    if (c == 'e' || c == 'E') {
                        return res * Math.pow(10, nextInt());
                    }
                    if (c < '0' || c > '9') {
                        throw new RuntimeException();
                    }
                    m /= 10;
                    res += (c - '0') * m;
                    c = get();
                }
            }
            return res * sgn;
        }

        public static boolean isWhitespace(int c) {
            return c == ' ' || c == '\n' || c == '\r' || c == '\t' || c == -1;
        }
    }

    static class OutputWriter {
        OutputStream stream;
        byte[] buf;
        int ptr;

        OutputWriter(OutputStream stream) {
            this.stream = stream;
            this.buf = new byte[65536];
            this.ptr = 0;
        }

        void print(long x) {
            // NOTE: A long is at most 20 bytes (including the sign).
            // Flush buf if buf has less than 20 empty bytes left.
            if (ptr + 20 > buf.length) {
                flushBuf();
            }
            boolean neg = x < 0;
            if (!neg) {
                // NOTE: Make x negative instead of positive.
                // This is to avoid the special case of
                // LONG.MIN_VALUE causing an overflow if converted
                // to its positive absolute value.
                x = -x;
            } else {
                buf[ptr++] = '-';
            }
            int offset = ptr;
            int size = 0;
            // NOTE: Use a do-while here to handle the x == 0 case.
            do {
                // NOTE: Use - here because x % 10 is negative.
                byte b = (byte) ('0' - (x % 10));
                x /= 10;
                buf[offset + size] = b;
                size++;
            } while (x != 0);
            for (int i = 0; i < (size >> 1); i++) {
                int j = size - i - 1;
                byte b = buf[offset + i];
                buf[offset + i] = buf[offset + j];
                buf[offset + j] = b;
            }
            ptr += size;
        }

        void print(char c) {
            if (ptr == buf.length) {
                flushBuf();
            }
            buf[ptr++] = (byte) c;
        }

        void print(String s) {
            int n = s.length();
            int i = 0;
            while (i < n) {
                if (ptr == buf.length) {
                    flushBuf();
                }
                int copySize = Math.min(buf.length - ptr, n - i);
                for (int j = 0; j < copySize; j++) {
                    buf[ptr++] = (byte) s.charAt(i + j);
                }
                i += copySize;
            }
        }

        void flushBuf() {
            try {
                stream.write(buf, 0, ptr);
                ptr = 0;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        void flush() {
            // Flush both this writer's own buffer and the output stream's
            // internal buffer.
            flushBuf();
            try {
                stream.flush();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        void close() {
            flushBuf();
            try {
                stream.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) {
        Solver solver = new Solver(System.in, System.out);
        solver.run();
    }
}
