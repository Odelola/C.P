
import java.io.*;
import java.util.*;

// https://codeforces.com/problemset/problem/1/A
public class A_Theatre_Square {

    public static void main(String[] args) throws IOException {
        // int t = scanInt();
        // while (t-- > 0) {
        solve();
        // }
    }

    public static void solve() throws IOException {
        int n = scanInt(), m = scanInt(), a = scanInt();

        int floorArea = n * m;
        int flagStoneArea = a * a;

        int flagStoneAmount = 0;

        boolean found = false;

        while (found == false) {
            flagStoneAmount++;
            int difference = (flagStoneAmount * flagStoneArea) - floorArea;

            if (difference < 0) {
                continue;
            }
            // 48 - 36 = 12 / 4 = 3 < 4 
            // 64 - 36 = 28 / 4 = 7 > 4
            if (difference / a >= a) {
                found = true;

                // break;
            }

            // flagStoneAmount++;
        }

        System.out.println(flagStoneAmount);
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
