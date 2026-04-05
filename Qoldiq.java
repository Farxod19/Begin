import java.util.Scanner;
public class Qoldiq {
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);
        int n, m, qoldiq, butun;

        System.out.print("n = ");
        n = few.nextInt();

        System.out.print("m = ");
        m = few.nextInt();

        qoldiq = n % m;
        butun = n/m;

        System.out.println("n % m = " + qoldiq);
        System.out.println("n/m = " + butun);
    }
}
