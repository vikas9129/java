//Write a Java program to solve quadratic equations (use if, else if and else).
import java.util.Scanner;
public class conditional2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        double a = sc.nextDouble();
        System.out.print("Enter b number: ");
        double b = sc.nextDouble();
        System.out.print("Enter c number: ");
        double c = sc.nextDouble();
        
        double result = b*b - 4*a*c;

        if(result>0){
            double root1 = (-b + Math.sqrt(result)) / (2 * a);
            double root2 = (-b - Math.sqrt(result)) / (2 * a);
            System.out.println("Roots are real and different.");
            System.out.println("Root 1: " + root1);
            System.out.println("Root 2: " + root2);
        }
        else if(result == 0){
            double root = -b / (2 * a);
            System.out.println("Roots are real and same.");
            System.out.println("Root: " + root);
        }
        else {
            System.out.println("Roots are complex and different.");
            double realPart = -b / (2 * a);
            double imaginaryPart = Math.sqrt(-result) / (2 * a);
            System.out.println("Root 1: " + realPart + " + " + imaginaryPart + "i");
            System.out.println("Root 2: " + realPart + " - " + imaginaryPart + "i");
        }


    }
    
}
