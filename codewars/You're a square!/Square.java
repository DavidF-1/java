public class Square {    
    public static boolean isSquare(int n) {
        if (n < 0) {
          return false;
        }
        long root = Math.round(Math.sqrt(n));
        return root * root == n;
    }
}
