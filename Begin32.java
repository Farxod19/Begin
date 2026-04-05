import java.util.Scanner;

public class Begin32 {
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);
        System.out.print("Gradus selsiyda: ");
        double T = few.nextDouble();
        
        double F = (T-32)*5/9;
        System.out.println("Faradeyda: " + F);
    }
}
