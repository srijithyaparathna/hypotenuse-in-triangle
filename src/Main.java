import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        double a ;
        double b ;
        double c ;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the length of side A : ");
        a=scanner.nextDouble();

        System.out.println("Enter the length of side B : ");
        b = scanner.nextDouble();

        c= Math.sqrt(Math.pow(a , 2) + Math.pow(b,2));


        System.out.println("Length of Side C is " + c + "cm");

        scanner.close();


    }
}