import java.util.Scanner;
public class Input {
    public static void main(String[] args){
        int age;
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        age = sc.nextInt();

        System.out.println("Age is: " + age);

    }
}
