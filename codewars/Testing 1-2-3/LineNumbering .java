import java.util.*;

public class LineNumbering {
    public static List<String> number(List<String> lines) {
      List<String> res = new ArrayList();
      int i = 1;
      for (String e : lines) {
        res.add(("" + i + ": ") + e);
        i++;
      }
      return res;
    }
}
