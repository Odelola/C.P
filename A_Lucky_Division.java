
import java.io.*;
import java.util.*;

// https://codeforces.com/problemset/problem/122/A
public class A_Lucky_Division {

    public static void main(String[] args) throws IOException {
        solve();
    }

    public static void solve() throws IOException {
        int num = scanInt();

        if (num % 4 == 0 || num % 7 == 0 || num % 47 == 0 ) {
            System.out.println("YES");
            return;
        }

        while (num > 0) {
            int remainder = num % 10;

            if (remainder != 4) {
                if (remainder != 7) {
                    System.out.println("NO");
                    return;
                }
            }
            num /= 10;
        }

        System.out.println("YES");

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
