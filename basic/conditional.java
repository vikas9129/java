import java.util.*;
public class conditional {
    public static void main(String[] args){
        System.out.println("Enter the age");
        Scanner inp = new Scanner(System.in);
        int age = inp.nextInt();
        if(age>20){
            System.out.println("adult");
        }
        else{
            System.out.println("not adult");
        }
        
    }
    
}
