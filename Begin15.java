import java.util.Scanner;

public class Begin15 {
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);
        System.out.print("S = ");
        double S = few.nextDouble();

        double pi = 3.14;
        double R = Math.sqrt(S/pi);
        double L = 2*pi*R;

        System.out.println("R = " + R);
        System.out.println("L = "  + L);

    }
}
