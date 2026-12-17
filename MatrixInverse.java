public class MatrixInverse {
    public static void main(String[] args) {

        double[][] a = {
            {1, 2},
            {3, 4}
        };

        double det = a[0][0] * a[1][1]
                   - a[0][1] * a[1][0];

        if (det == 0) {
            System.out.println("Inverse not possible");
        } else {
            System.out.println("Inverse Matrix:");

            System.out.println(a[1][1] / det + " "
                    + (-a[0][1]) / det);

            System.out.println((-a[1][0]) / det + " "
                    + a[0][0] / det);
        }
    }
}