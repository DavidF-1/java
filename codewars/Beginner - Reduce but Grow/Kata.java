public class Kata{
  public static int grow(int[] x){
    int res = 1;
    for (int e: x) {
      res *= e;
    }
    return res;
  }
}
