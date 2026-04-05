import java.util.Scanner;

public class Begin35 {
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);

        System.out.print("Qayiqni tezligini kiriting(km/s): ");
        int v = few.nextInt();

        System.out.print("Oqimni tezligini kiriting(km/s): ");
        int u = few.nextInt();

        System.out.print("T1 = ");
        int t1 = few.nextInt();
        System.out.print("T2 = ");
        int t2 = few.nextInt();

        int S = (v+u)*t1 + (v-u)*t2;

        System.out.println("S = " + S);

    }
}
