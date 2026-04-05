import java.util.Scanner;

public class MaxValue {
    public static void main(String[] args) {
        byte max = Byte.MAX_VALUE;
        byte min = Byte.MIN_VALUE;

        System.out.println("Max = " + max);
        System.out.println("Min = " + min);

        max = (byte) (max + 1);
        System.out.println("Max + 1 = " + max);
    }
}
