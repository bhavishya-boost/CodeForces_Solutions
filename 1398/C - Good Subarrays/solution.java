import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
 
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            String s = br.readLine().trim();
 
            Map<Integer, Integer> map = new HashMap<>();
            map.put(0, 1);
 
            int pref = 0;
            long ans = 0;
 
            for (int i = 0; i < n; i++) {
                int val = (s.charAt(i) - '0') - 1;
                pref += val;
 
                int count = map.getOrDefault(pref, 0);
                ans += count;
                map.put(pref, count + 1);
            }
            sb.append(ans).append('
');
        }
        System.out.print(sb);
    }
}