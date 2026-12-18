public class Counter {
    public static int countSheeps(Boolean[] arrayOfSheeps) {
      int res = 0;
      for(Boolean b: arrayOfSheeps){
        if(b==null) continue;
        if(b==true) res +=1;
      }
        return res;
    }
}
