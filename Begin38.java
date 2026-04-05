import java.util.Scanner;

public class Begin38 {
    public static void main(String[] args) {
        Scanner few = new Scanner(System.in);

        System.out.print("A = ");
        int A = few.nextInt();
        System.out.print("B = ");
        int B = few.nextInt();

        int x = -B/A;

        System.out.println("x teng: " + x);
    }
}
