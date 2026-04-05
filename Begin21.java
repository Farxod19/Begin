import java.util.Scanner;

public class Begin21 {
    public static void main(String[] args){
        Scanner few = new Scanner(System.in);
        System.out.print("x1 = ");
        double x1 = few.nextDouble();

        System.out.print("y1 = ");
        double y1 = few.nextDouble();
        
        System.out.print("x2 = ");
        double x2 = few.nextDouble();
        
        System.out.print("y2 = ");
        double y2 = few.nextDouble();

        System.out.print("x3 = ");
        double x3 = few.nextDouble();
        
        System.out.print("y3 = ");
        double y3 = few.nextDouble();

        double a = Math.sqrt( Math.pow(x2-x1, 2) + Math.pow(y2-y1, 2) );
        double b = Math.sqrt( Math.pow(y3-y2, 2) + Math.pow(x3-x2, 2) );
        double c = Math.sqrt( Math.pow(x1-x3, 2) + Math.pow(y1-y3, 2) );

        double p = (a+b+c)/2;
        double S = Math.sqrt( p*(p-a)*(p-b)*(p-c) );
        
        System.out.println("P = " + p);
        System.out.println("S = " + S);

    }
}
