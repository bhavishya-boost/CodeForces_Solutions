import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
 
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            int[] a = new int[n];
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                a[i] = Integer.parseInt(st.nextToken());
            }
 
            int l = 0, r = n - 1;
            while (l <= r) {
                sb.append(a[l++]).append(' ');
                if (l <= r) {
                    sb.append(a[r--]).append(' ');
                }
            }
            sb.append('
');
        }
        System.out.print(sb);
    }
}