import java.util.Scanner;

public class Begin36 {
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);

        System.out.print("V1 tezligini kiriting(km/s): ");
        int v1 = few.nextInt();

        System.out.print("V2 tezligini kiriting(km/s): ");
        int v2 = few.nextInt();

        System.out.print("S = ");
        int S = few.nextInt();
        System.out.print("T = ");
        int t = few.nextInt();

        int S1 = v1*t;
        int S2 = v2*t;
        int sum = S+S1+S2;

        System.out.println("Masofa: " + sum);

    }
}
