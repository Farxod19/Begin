import java.util.Scanner;

public class Begin30 {
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);

        System.out.print("radian: ");
        double a = few.nextDouble();

        double radian = a*180/3.14;
        System.out.println("gradus: " + radian); 
    }
}
