import java.util.Scanner;
public class Table {

    public static void main(String[] args){

        int n;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to print multiplication table:");
        n = sc.nextInt();

        for (int i = 1; i<=n; i++){
            for(int j=1; j<=10; j++){
                System.out.println(i +" x " + j +" = " + i*j);       
            }
            System.out.println("Multiplication table of " + i + " is completed");
        }

        sc.close();
        
    }
    
}
