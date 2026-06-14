import java.io.*;
import java.util.*;
SUBMISSION https://codeforces.com/contest/2233/submission/377997324 BY https://codeforces.com/profile/jamshed20 FOR https://codeforces.com/contest/2233/problem/F
public class MAIN {
    static class FastReader {
        BufferedReader br;
        StringTokenizer st;

        FastReader() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (st == null || !st.hasMoreElements()) {
                try {
                    String line = br.readLine();
                    if (line == null)
                        return null;
                    st = new StringTokenizer(line);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }

        long nextLong() {
            String s = next();
            if (s == null)
                return -1;
            return Long.parseLong(s);
        }
    }

    static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    static long[] getDivisors(long n) {
        int cnt = 0;
        for (long i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                cnt++;
                if (i * i != n)
                    cnt++;
            }
        }
        long[] divs = new long[cnt];
        int ptr = 0;
        for (long i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                divs[ptr++] = i;
                if (i * i != n)
                    divs[ptr++] = n / i;
            }
        }
        Arrays.sort(divs);
        return divs;
    }

    static long[] getPrimeFactors(long n) {
        long[] temp = new long[20];
        int ptr = 0;
        for (long i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                temp[ptr++] = i;
                while (n % i == 0)
                    n /= i;
            }
        }
        if (n > 1)
            temp[ptr++] = n;
        return Arrays.copyOf(temp, ptr);
    }

    public static void main(String[] args) throws Exception {
        FastReader fr = new FastReader();

        long n = fr.nextLong();
        long a = fr.nextLong();
        long b = fr.nextLong();

        long g = gcd(a, b);
        long X = a / g;
        long Y = b / g;

        long[] divX = getDivisors(X);
        long[] divY = getDivisors(Y);
        long[] primesX = getPrimeFactors(X);
        long[] primesY = getPrimeFactors(Y);

        int S1 = divX.length;
        int S2 = divY.length;

        int[][] forwardX = new int[S1][];
        for (int i = 0; i < S1; i++) {
            int cnt = 0;
            for (int j = i; j < S1; j++) {
                if (divX[j] % divX[i] == 0)
                    cnt++;
            }
            forwardX[i] = new int[cnt];
            int ptr = 0;
            for (int j = i; j < S1; j++) {
                if (divX[j] % divX[i] == 0)
                    forwardX[i][ptr++] = j;
            }
        }

        int[][] forwardY = new int[S2][];
        for (int i = 0; i < S2; i++) {
            int cnt = 0;
            for (int j = i; j < S2; j++) {
                if (divY[j] % divY[i] == 0)
                    cnt++;
            }
            forwardY[i] = new int[cnt];
            int ptr = 0;
            for (int j = i; j < S2; j++) {
                if (divY[j] % divY[i] == 0)
                    forwardY[i][ptr++] = j;
            }
        }

        int[][] nextX = new int[S1][primesX.length];
        for (int i = 0; i < S1; i++) {
            for (int pIdx = 0; pIdx < primesX.length; pIdx++) {
                long p = primesX[pIdx];
                if ((X / divX[i]) % p == 0) {
                    nextX[i][pIdx] = Arrays.binarySearch(divX, divX[i] * p);
                } else {
                    nextX[i][pIdx] = -1;
                }
            }
        }

        int[][] nextY = new int[S2][primesY.length];
        for (int i = 0; i < S2; i++) {
            for (int qIdx = 0; qIdx < primesY.length; qIdx++) {
                long q = primesY[qIdx];
                if ((Y / divY[i]) % q == 0) {
                    nextY[i][qIdx] = Arrays.binarySearch(divY, divY[i] * q);
                } else {
                    nextY[i][qIdx] = -1;
                }
            }
        }

        long[] dp = new long[S1 * S2];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        for (int i = 0; i < S1; i++) {
            for (int j = 0; j < S2; j++) {
                long currentDp = dp[i * S2 + j];
                if (currentDp == Long.MAX_VALUE)
                    continue;

                for (int pIdx = 0; pIdx < primesX.length; pIdx++) {
                    int nextI = nextX[i][pIdx];
                    if (nextI == -1)
                        continue;

                    long p = primesX[pIdx];
                    for (int nextJ : forwardY[j]) {
                        long cy = divY[nextJ] / divY[j];
                        long cost = p > cy ? p : cy;

                        long nextDp = currentDp + cost;
                        int idx = nextI * S2 + nextJ;
                        if (nextDp < dp[idx]) {
                            dp[idx] = nextDp;
                        }
                    }
                }

                for (int qIdx = 0; qIdx < primesY.length; qIdx++) {
                    int nextJ = nextY[j][qIdx];
                    if (nextJ == -1)
                        continue;

                    long q = primesY[qIdx];
                    for (int nextI : forwardX[i]) {
                        long cx = divX[nextI] / divX[i];
                        long cost = cx > q ? cx : q;

                        long nextDp = currentDp + cost;
                        int idx = nextI * S2 + nextJ;
                        if (nextDp < dp[idx]) {
                            dp[idx] = nextDp;
                        }
                    }
                }
            }
        }

        System.out.println(dp[S1 * S2 - 1]);
    }
}