import java.util.Scanner;
public class Multiplication {
    public static void main(String[] args){

        int a,b;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of a:");
        a = sc.nextInt();
        System.out.print("Enter the value of b:");
        b = sc.nextInt();

        int sum = a*b;
        System.out.println("Multiplication of two numbers is :" + sum);

        sc.close();
    }
    
}
