
import java.io.*;
import java.util.*;

// https://codeforces.com/contest/2234/problem/B
public class BPalindromeTwelveAndTwoTerms {

    public static void main(String[] args) throws IOException {
        int t = scanInt();
        while (t-- > 0) {
            solve();
        }
    }

    /**
     * ============PAST CONTEST SOLVING FOR CONTEST I PARTICIPATED IN============
     * 1. For this, it is aboUT being smart, we say that a is congurent to n meaning that whatever remains when we divide a is what should remains we divide n.
     * 2. Knowing this it means that 
     *      1 % 12 - 1
     *      2 % 12 - 2
     *          ||         
     *          ||
     *          ||
     *           ⌄
     *      10 % 12 = 10 (but it is not a palindrome, therefore the next palindrome we can get for 10 is 22
     *      11 % 12 = 11
     * 3. This means that 10 is the only unique scenario there. We can just return all these values as our palindrome and then subtract it from n to represent the b
     * 4. This also makes sense as a number divided by 12 is a just its dividend plus remainder where remainder is a - the palindrome and the dividend is b.
     * **/
    public static void solve() throws IOException {
        long num = scanLong();
        if( num == 10) {
            System.out.println(-1);
            return;
        }

       
        long a = num % 12 == 10 ? 22 : num % 12;

        long b = num - a;

        System.out.printf("%d %d\n", a, b);
        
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
