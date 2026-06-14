
import java.io.*;
import java.util.*;

// https://codeforces.com/contest/2200/problem/C
public class CSpecialtyString {

    public static void main(String[] args) throws IOException {
        int t = scanInt();
        while (t-- > 0) {
            solve();
        }
    }

    /**
     * 1. Rather than turning twin characters to asterisk how about we just replace it instead. It will only be valid if the string is empty at the end.
     * 2. This implementation only works when the array length is greater than 1. So we iterate while the string is not empty, starting from 1, if  the string has a cotinguous twin at index of (i, i+1) replace it with nothing store, store the new string and then start the iteration by resetting the index back to 1. We also store the string temporarily before all these checks.
     * 3. If by any chance nothing works, check whether the string we stored is equal to the string that has gone through iteration if it is return NO it means we could not find contiguous.
     * 4. After the loop is finished return YES as it is guaranteed that it is going to be empty ans all were continguous after multiple replacement.
     */
    public static void solve() throws IOException {
        int num = scanInt();

        String str = scanString();
        if (num == 1) {
            System.out.println("NO");
            return;
        }

        while (!str.isEmpty()) {
            int index = 1;
            String temp = str;
            for (int i = index; i <= str.length() - 1; i++) {
                if (str.charAt(i) == str.charAt(i - 1)) {
                    String newString = str.replaceFirst(String.valueOf((char) str.charAt(i)).repeat(2), "");
                    str = newString;
                    index = 1;
                }
            }

            if (temp.equals(str)) {
                System.out.println("NO");
                return;
            }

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
