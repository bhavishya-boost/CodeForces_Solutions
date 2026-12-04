import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
 
        while (t-- > 0) {
            int m = Integer.parseInt(br.readLine().trim());
            int[][] days = new int[m][];
 
            for (int i = 0; i < m; i++) {
                int n = Integer.parseInt(br.readLine().trim());
                days[i] = new int[n];
                StringTokenizer st = new StringTokenizer(br.readLine());
                for (int j = 0; j < n; j++) {
                    days[i][j] = Integer.parseInt(st.nextToken());
                }
            }
 
            Set<Integer> seen = new HashSet<>();
            int[] winners = new int[m];
            boolean possible = true;
 
            for (int i = m - 1; i >= 0; i--) {
                int winner = -1;
                for (int p : days[i]) {
                    if (!seen.contains(p)) {
                        winner = p;
                    }
                    seen.add(p);
                }
                if (winner == -1) {
                    possible = false;
                    break;
                }
                winners[i] = winner;
            }
 
            if (!possible) {
                sb.append(-1).append('
');
            } else {
                for (int i = 0; i < m; i++) {
                    sb.append(winners[i]).append(i == m - 1 ? '
' : ' ');
                }
            }
        }
        System.out.print(sb);
    }
}