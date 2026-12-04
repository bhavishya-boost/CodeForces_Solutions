import java.io.*;
 
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
 
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            String s = br.readLine().trim();
 
            StringBuilder ans = new StringBuilder();
            int i = 0;
            while (i < n) {
                char c = s.charAt(i);
                ans.append(c);
                i++;
                while (i < n && s.charAt(i) != c) {
                    i++;
                }
                i++;
            }
            sb.append(ans).append('
');
        }
        System.out.print(sb);
    }
}