public class Kata {
    public static String expandedForm(int num) {
      String s = Integer.toString(num);
      StringBuilder result = new StringBuilder();
      for (int i = 0; i < s.length(); i++){
        char c = s.charAt(i);
        if(c != '0'){
          if (result.length() > 0){
            result.append(" + ");
          }
          result.append(c);
          int zeros = s.length() - i - 1;
          result.append("0".repeat(zeros));
        }
      }
      return result.toString();
    }
}
