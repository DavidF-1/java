public class TwiceAsOld {

    public static int twiceAsOld(int dadYears, int sonYears) {
      int res = (dadYears - (sonYears * 2));
      return (res < 0)? -res: res;
    }

}
