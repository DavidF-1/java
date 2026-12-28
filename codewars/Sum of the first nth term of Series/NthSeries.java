public class NthSeries {
	public static String seriesSum(int n) {
		// Happy Coding ^_^
    double sum = 0.0;
    for (int i = 0; i < n; i++){
      sum += 1.0 / ( 1 + i * 3);
    }
    return String.format(java.util.Locale.ROOT, "%.2f", sum);
	}
}
