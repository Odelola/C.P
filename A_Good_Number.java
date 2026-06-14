
import java.io.*;
import java.util.*;

// https://codeforces.com/contest/365/problem/A
public class A_Good_Number {

    public static void main(String[] args) throws IOException {
        // int t = scanInt();
        // while (t-- > 0) {
        solve();
        // }
    }

    public static void solve() throws IOException {
        int iterationNum = scanInt(), kGood = scanInt();

        boolean[] arr = new boolean[kGood + 1];

        Set<Long> arraySet = new HashSet<>();

        long total = 0;
        boolean seenZero = false;
        while (iterationNum-- > 0) {
            long num = scanLong();
            String str = num + "";

            if (str.length() < kGood + 1) {
                continue;
            }
            if (!arraySet.add(num)) {
                total++;
                continue;
            }

            for (char ch : str.toCharArray()) {
                int index = ch - '0';
                if(index > kGood) continue;
                    if(!arr[index]) arr[index] = true;
            }

            boolean hasFalse = false;
            for(int i = 0; i < arr.length; i++){

                if(!arr[i]) {hasFalse = true; break;}
            }
                if(!hasFalse) total++;

            Arrays.fill(arr, false);

        }
            System.out.println(total);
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
