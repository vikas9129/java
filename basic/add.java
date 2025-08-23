import java.util.Scanner;
public class add {
    public static void main(String[] args) {
        Scanner inp = new Scanner (System.in);
        System.out.print("Enter the First number:  ");
        int num1 = inp.nextInt();
        System.out.print("Enter the Second number: ");
        int num2 = inp.nextInt();
        int sum = num1 + num2;
        System.out.println("The sum of " + num1 + " and " + num2 + " is: " + sum);
        inp.close();
    }
}
