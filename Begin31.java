import java.util.Scanner;

public class Begin31 {
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);
        System.out.print("Faradey: ");
        double F = few.nextDouble();
        
        double T = (F-32)*5/9;
        System.out.println("Gradus selsiyda: " + T);
    }
}
