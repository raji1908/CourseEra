import java.util.Scanner;

public class Fibonacci {
  private static long calc_fibFast(int n) {
    if (n <= 1)
      return n;

    long[] seriers = new long[n+1];
    seriers[0] = 0;
    seriers[1] = 1;
    for(int i=2; i<n+1; i++)
    {
        seriers[i] = seriers[i - 1] + seriers[i - 2];
    }
    return seriers[n];
  }

  public static void main(String args[]) {
          Scanner in = new Scanner(System.in);
          int n = in.nextInt();
          System.out.println(calc_fibFast(n));
  }
}
