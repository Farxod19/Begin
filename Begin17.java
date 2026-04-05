import java.util.Scanner;

public class Begin17 {
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);
        System.out.print("A = ");
        double A = few.nextDouble();

        System.out.print("B = ");
        double B = few.nextDouble();
        System.out.print("C = ");
        double C = few.nextDouble();

        double S1 = Math.abs(C-A);
        double S2 = Math.abs(C-B);
        double S = S1+S2;

        System.out.println(S);
    }
}
