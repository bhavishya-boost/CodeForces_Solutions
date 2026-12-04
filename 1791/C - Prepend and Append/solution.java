import java.io.*;
 
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
 
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            String s = br.readLine().trim();
 
            int l = 0, r = n - 1;
            while (l < r && s.charAt(l) != s.charAt(r)) {
                l++;
                r--;
            }
            sb.append(r - l + 1).append('
');
        }
        System.out.print(sb);
    }
}