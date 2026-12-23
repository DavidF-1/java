import java.util.Arrays;
import java.util.Comparator;

public class Order {
  public static String order(String words) {
    if (words == null || words.isEmpty()) {
      return "";
    }
    return Arrays.stream(words.split(" "))
      .sorted(Comparator.comparingInt(Order::extractDigit))
      .reduce((a, b) -> a + " " + b)
      .orElse("");
    }
  
  private static int extractDigit(String word) {
    for (int i = 0; i < word.length(); i++) {
      char c = word.charAt(i);
      if (Character.isDigit(c)) {
        return c - '0';
      }
    }
    return Integer.MAX_VALUE;
  }
}
