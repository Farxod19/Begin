import java.util.Scanner;

public class Begin13 {
    public static void main(String[] args) {
        Scanner few = new Scanner(System.in);

        System.out.print("R1 = ");
        double R1 = few.nextDouble();
        System.out.print("R2 = ");
        double R2 = few.nextDouble();

        double pi = 3.14;
        double S1 = pi*R1;
        double S2 = pi*R2;
        double S3 = pi*(R1-R2);

        System.out.println("s1 = " + S1);
        System.out.println("s2 = " + S2);
        System.out.println("s3 = " + S3);

    }
}
