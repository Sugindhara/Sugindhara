import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int prev = sc.nextInt();
        for (int i = 1; i < n; i++) {
            int current = sc.nextInt();
            System.out.print(Math.max(prev, current));
            if (i < n - 1) {
                System.out.print(" ");
            }
            prev = current;
        }
    }
}
