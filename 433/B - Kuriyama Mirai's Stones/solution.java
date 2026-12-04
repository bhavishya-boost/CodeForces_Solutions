import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
 
        long[] v = new long[n];
        long[] sorted = new long[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            v[i] = Long.parseLong(st.nextToken());
            sorted[i] = v[i];
        }
        Random rnd = new Random();
        for (int i = n - 1; i > 0; i--) {
            int j = rnd.nextInt(i + 1);
            long tmp = sorted[i];
            sorted[i] = sorted[j];
            sorted[j] = tmp;
        }
        Arrays.sort(sorted);
 
        long[] pref1 = new long[n + 1];
        long[] pref2 = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            pref1[i] = pref1[i - 1] + v[i - 1];
            pref2[i] = pref2[i - 1] + sorted[i - 1];
        }
 
        int m = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
        while (m-- > 0) {
            st = new StringTokenizer(br.readLine());
            int type = Integer.parseInt(st.nextToken());
            int l = Integer.parseInt(st.nextToken());
            int r = Integer.parseInt(st.nextToken());
 
            if (type == 1) {
                sb.append(pref1[r] - pref1[l - 1]).append('
');
            } else {
                sb.append(pref2[r] - pref2[l - 1]).append('
');
            }
        }
        System.out.print(sb);
    }
}