import java.util.Scanner;
public class LargestofThree {
    public static void main(String[] args){

        int a, b, c;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of a:");
        a= sc.nextInt();

        System.out.print("Enter the value of b:");
        b = sc.nextInt();

        System.out.print("Enter the value of c:");
        c = sc.nextInt();

        if( a> b && a>c){
            System.out.println("The Largest Number is A - "+a);
        }
        else if(b>a && b>c){
            System.out.println("The Largest Number is B - "+b);
        }
        else{
            System.out.println("The Largest Number is C - "+c);
        }

        sc.close();
    }
}
