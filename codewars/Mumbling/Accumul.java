public class Accumul {
    public static String accum(String s) {
      StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < s.length(); i++) {
            if (i > 0) {
                result.append("-");
            }
            
            char c = s.charAt(i);
            // Append the character lowercase/uppercase appropriately
            result.append(Character.toUpperCase(c));
            for (int j = 0; j < i; j++) {
                result.append(Character.toLowerCase(c));
            }
        }
        
        return result.toString();
    }
}
