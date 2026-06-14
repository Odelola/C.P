
import java.io.*;
import java.util.*;

// https://codeforces.com/problemset/problem/1883/B
public class BChemistry {

    public static void main(String[] args) throws IOException {
        int t = scanInt();
        while (t-- > 0) {
            solve();
        }
    }


    /**
     * 1. A palindrome must have at least 0 or 1 character that has a odd number frequency for it to be valid.
     * 2. If N is the number of total characters with odd numbers frequency in the array, then removing all k must be lesser than or equal to 1
     * 3. N > K+1 is just a rewritten version of what was said in number 2 
     * **/
    public static void solve() throws IOException {
        int n = scanInt(), k = scanInt();
        String str = scanString();

        int[] arr = new int[26];

        for (char ch : str.toCharArray()) {
            arr[ch - 'a']++;
        }

        int oddTotal = 0;
        for (int num : arr) {
            if (num % 2 == 1) {
                oddTotal++;
            }
        }

        System.out.println(oddTotal > k + 1 ? "NO" : "YES");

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
