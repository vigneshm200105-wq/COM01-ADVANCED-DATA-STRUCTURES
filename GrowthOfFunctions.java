public class GrowthOfFunctions {

    public static void main(String[] args) {

        int n = 10;

        System.out.println("Growth of Functions");
        System.out.println("-------------------");

        System.out.println("n\tO(1)\tO(log n)\tO(n)\tO(n log n)\tO(n^2)");

        for (int i = 1; i <= n; i++) {

            int constant = 1;
            int logarithmic = (int)(Math.log(i) / Math.log(2));
            int linear = i;
            int nlogn = (int)(i * (Math.log(i) / Math.log(2)));
            int quadratic = i * i;

            System.out.println(i + "\t" +
                    constant + "\t" +
                    logarithmic + "\t\t" +
                    linear + "\t" +
                    nlogn + "\t\t" +
                    quadratic);
        }
    }
}