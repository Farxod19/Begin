import java.util.Scanner;

public class Begin10 {
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);

        System.out.print("a = ");
        double a = few.nextDouble();

        System.out.print("b = ");
        double b = few.nextDouble();

        System.out.println("s1 = " + (a+b));
        System.out.println("s2 = " + (a*b));
        System.out.println("s3 = " + Math.sqrt(a));
        System.out.println("s4 = " + Math.sqrt(b));

    }
}
