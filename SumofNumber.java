import java.util.Scanner;

public class SumofNumber {
    public static void main(String[] args){
        int num;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        num = sc.nextInt();

        int sum =0;
        
        while (num > 0){
        int lastNum = num%10;
        sum = sum + lastNum;
        num = num/10;
        }

        System.out.print("Sum of the digits is: "+sum);

        sc.close();
    }
}
