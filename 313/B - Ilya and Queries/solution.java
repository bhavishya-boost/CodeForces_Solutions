import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine().trim();
        int n = s.length();
 
        int[] pref = new int[n];
        for (int i = 1; i < n; i++) {
            pref[i] = pref[i - 1] + (s.charAt(i) == s.charAt(i - 1) ? 1 : 0);
        }
 
        int m = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
        while (m-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int l = Integer.parseInt(st.nextToken());
            int r = Integer.parseInt(st.nextToken());
            sb.append(pref[r - 1] - pref[l - 1]).append('
');
        }
        System.out.print(sb);
    }
}