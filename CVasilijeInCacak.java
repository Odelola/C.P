
import java.io.*;
import java.util.*;

//https://codeforces.com/contest/1878/problem/C
public class CVasilijeInCacak {

    public static void main(String[] args) throws IOException {
        int t = scanInt();
        while (t-- > 0) {
            solve();
        }
    }

    /**
     * 1. If we have all numbers from 1 to n, the minimum sum which is the minimum from 1 to k is calculated by mathematical induction formula.
     * 2. We need this information as the sum x we are expected to check can never be lesser than it. To calculate the maximum sum we take all numbers from n up to n-k which is last k numbers.
     * 3. To get the sum we first get the total of 1 to n and then the total 1 to n -k that is every number exclduing the last k numbers.
     * 4. We then check if the sum k that we are expected to chek is within the range of two sum, it is valid otherwise it is not valid. 
     * **/
    public static void solve() throws IOException {
       long n = scanLong(), k = scanLong(), x= scanLong();

       long minSum = (k * (k + 1)) /2;
       long maxSum = (n * (n + 1 )) / 2 - ((n - k) * (n - k + 1)) / 2;

       if(x >= minSum && x <= maxSum) System.out.println("YES");
       else  System.out.println("NO");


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
