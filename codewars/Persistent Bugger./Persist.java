class Persist {
 public static int persistence(long n) {
        int count = 0;

        while (n >= 10) {
            long product = 1;
            long current = n;

            while (current > 0) {
                product *= current % 10;
                current /= 10;
            }

            n = product;
            count++;
        }
        return count;
    }
}
