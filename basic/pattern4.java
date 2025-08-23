import java.util.Scanner;
public class pattern4 {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        int n = inp.nextInt();

        for(int i=1; i<=n; i++) {
            for(int j=n; j>=i; j--) {
                System.out.print(i);
            }
            System.out.println("");
        }   
    }
}
