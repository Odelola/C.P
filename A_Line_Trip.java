
import java.io.*;
import java.util.*;

// https://codeforces.com/problemset/problem/1901/A
public class A_Line_Trip {

    public static void main(String[] args) throws IOException {
        int t = scanInt();
        while (t-- > 0) {
            solve();
        }
    }

    public static void solve() throws IOException {
        int n = scanInt(), destination = scanInt();
        List<Integer> list = new ArrayList<>();

        list.add(0);

        for (int i = 0; i < n; i++){
            list.add(scanInt());
        }

        list.add(destination);

        n = list.size();

        int minPetrol = Integer.MIN_VALUE; 

        for(int i = 1; i < n; i++){
            if(i == n - 1){
                minPetrol = Math.max(minPetrol, 2 * (list.get(i) - list.get(i -1)));
            } else{
                minPetrol = Math.max(minPetrol, list.get(i) - list.get(i -1));
            }
        }

        System.out.println(minPetrol);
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
