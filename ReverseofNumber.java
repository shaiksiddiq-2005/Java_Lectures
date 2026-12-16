import java.util.Scanner;
public class ReverseofNumber {
    public static void main(String[] args){

        int num;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        num = sc.nextInt();

        int reverse = 0;

        while (num> 0){
            int lastNum = num%10;
            reverse = reverse*10 + lastNum;

            num = num/10;
            
        }
        System.out.print("Reverse of the number is: "+reverse);

        sc.close();
    }
}
