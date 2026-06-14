import java.io.*;
import java.util.*;

// https://codeforces.com/problemset/problem/263/A
public class A_Beautiful_Matrix {
    public static void main(String[] args) throws IOException {
        solve();
    }

    public static void solve() throws IOException {
        boolean foundOne = false;
        int row = -1, column = -1;
        int lineCount = 0;

        outerLoop:
        while (foundOne == false) {
            int[] matrixRow = scanIntArray(5);

            for (int i = 0; i < matrixRow.length; i++) {
                if (matrixRow[i] == 1) {
                    row = lineCount;
                    column = i;
                    foundOne = true;
                    break outerLoop;
                }
            }
            lineCount++;

        }

        System.out.println(Math.abs(column - 2) + Math.abs(row - 2));
    }

    static int MOD = 1_000_000_007;
    static int INF = (int) 1e9;
    static long fact[];
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
    static StringTokenizer st;

    static int scanInt() throws IOException {
        return Integer.parseInt(nextToken());
    }

    static long scanLong() throws IOException {
        return Long.parseLong(nextToken());
    }

    static String scanString() throws IOException {
        return nextToken();
    }

    static int[] scanIntArray(int size) throws IOException {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = scanInt();
        }
        return array;
    }

    static long[] scanLongArray(int size) throws IOException {
        long array[] = new long[size];
        for (int i = 0; i < size; i++) {
            array[i] = scanLong();
        }
        return array;
    }

    static int GCD(int a, int b) {
        return (b == 0) ? (a) : GCD(b, a % b);
    }

    static int LCM(int a, int b) {
        return ((a * b) / GCD(a, b));
    }

    static String nextToken() throws IOException {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return st.nextToken();
    }
}