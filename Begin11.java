import java.util.Scanner;

public class Begin11 {
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);

        System.out.print("a = ");
        double a = few.nextDouble();

        System.out.print("b = ");
        double b = few.nextDouble();

        System.out.println("s1 = " + (a+b));
        System.out.println("s2 = " + (a*b));
        System.out.println("s3 = " + Math.abs(a));
        System.out.println("s4 = " + Math.abs(b));

    }
}
