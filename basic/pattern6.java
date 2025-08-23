// pattern 3 4 7
//         7 5 12
//         12 6 18
//         18 8 24
import java.util.Scanner;
public class pattern6 {
    public static void main(String[] args)
    {
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n = inp.nextInt();
        int First = 3, Second = 4;

        for(int i=1; i<=n; i++) {
            int Third = First + Second;
            System.out.print(First + " " + Second + " " + Third);
            System.out.println();
            First = Third;
            Second ++;
        }
        inp.close();

    }
}
    

