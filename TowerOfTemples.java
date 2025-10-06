import java.util.*;

public class TowerOfTemples {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(hanoiMoves(n));
    }

    static int hanoiMoves(int n) {
        if (n == 0) return 0;
        return 2 * hanoiMoves(n - 1) + 1;
    }
}
