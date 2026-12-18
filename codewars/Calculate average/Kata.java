public class Kata {
    public static double findAverage(int[] array) {
      double avg = 0.0;
      if(array == null || array.length == 0){
        return 0.0;
      }
      for(int num: array){
        avg += (double) num;
      }
        return avg/array.length;
    }
}
