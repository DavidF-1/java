public class Kata {
  public static boolean betterThanAverage(int[] classPoints, int yourPoints) {
    double avg = 0.0;
    for(int i = 0; i < classPoints.length; i++) {
      avg += classPoints[i];
    }
    avg /= classPoints.length;
    return yourPoints > avg;
  }
}
