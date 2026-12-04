import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
 
        int[] a = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(st.nextToken());
        }
 
        int[] t = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            t[i] = Integer.parseInt(st.nextToken());
        }
 
        int base = 0;
        for (int i = 0; i < n; i++) {
            if (t[i] == 1) {
                base += a[i];
            }
        }
 
        int extra = 0;
        for (int i = 0; i < k; i++) {
            if (t[i] == 0) {
                extra += a[i];
            }
        }
 
        int maxExtra = extra;
        for (int i = k; i < n; i++) {
            if (t[i] == 0) extra += a[i];
            if (t[i - k] == 0) extra -= a[i - k];
            maxExtra = Math.max(maxExtra, extra);
        }
 
        System.out.println(base + maxExtra);
    }
}