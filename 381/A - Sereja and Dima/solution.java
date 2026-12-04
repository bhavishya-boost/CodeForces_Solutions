import java.util.Scanner;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
 
        int l = 0, r = n - 1;
        int sereja = 0, dima = 0;
        boolean serejaTurn = true;
 
        while (l <= r) {
            int picked;
            if (a[l] >= a[r]) {
                picked = a[l++];
            } else {
                picked = a[r--];
            }
 
            if (serejaTurn) {
                sereja += picked;
            } else {
                dima += picked;
            }
            serejaTurn = !serejaTurn;
        }
 
        System.out.println(sereja + " " + dima);
    }
}