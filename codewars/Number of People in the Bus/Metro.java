import java.util.ArrayList;

class Metro {
  public static int countPassengers(ArrayList<int[]> stops) {
    int res = 0;
    for(int[] i : stops){
      res = res + i[0];
      res = res - i[1];
    }
    return res;
  }
}
