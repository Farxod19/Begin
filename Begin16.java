import java.util.Scanner;

public class Begin16 {
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);
        System.out.print("x1 = ");
        double x1 = few.nextDouble();

        System.out.print("x2 = ");
        double x2 = few.nextDouble();

        System.out.println("Natija: " + Math.abs(x2-x1));
    }
}
