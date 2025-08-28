import java.util.*;

public class LagrangeInterpolation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of terms: ");
        int n = sc.nextInt();

        double[] x = new double[n];
        double[] y = new double[n];

        System.out.println("Enter all the x and y values: ");
        for (int i = 0; i < n; i++) {
            x[i] = sc.nextDouble();
            y[i] = sc.nextDouble();
        }

        System.out.println("x = " + Arrays.toString(x));
        System.out.println("y = " + Arrays.toString(y));
        System.out.print("Enter a point to find its value: ");
        double xp = sc.nextDouble();

        double yp = 0;
        for (int i = 0; i < n; i++) {
            double term = 1;
            for (int j = 0; j < n; j++) {
                if (j != i) {
                    term *= (xp - x[j]) / (x[i] - x[j]);
                }
            }
            yp += term * y[i];
        }
        System.out.println("The estimated value of f(" + xp + ") = " + yp);

        sc.close();
    }
}
