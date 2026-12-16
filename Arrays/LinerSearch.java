// package Arrays;
// import java.util.Scanner;
// public class LinerSearch{
//     public static void main(String[] args){

//         Scanner sc = new Scanner(System.in);

//         int[] arr = {1,5,3,2,4};
//         boolean Found  = false;
//         System.out.print("Enter the target value tosearch in the array: ");
//         int targetValue = sc.nextInt();

//         for(int i =0; i<arr.length; i++)
//             {
//                 if(arr[i] == targetValue){
//                    Found = true;
//                 }
//         }

//         if(Found){
//             System.out.println("Target value is found in the array");
//         }
//         else{
//             System.out.println("Target value was not found in the array");
//         }

//         sc.close();
        
//     }
// }




// SIMPLELYYYY 

package Arrays;
import java.util.Scanner;
public class LinerSearch{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int[] arr = {1,5,3,2,4};
        boolean Found  = false;

        System.out.print("Enter the target value tosearch in the array: ");
        int targetValue = sc.nextInt();

        linersearch(targetValue, arr, Found);
            

        sc.close();
        
    }

    static void linersearch(int targetValue, int[] arr, boolean Found){

        System.out.println(" Function activated!!!!");
        for(int i =0; i<arr.length; i++)
            {
                if(arr[i] == targetValue){
                   System.out.println("Target value is found in the array, at index: "+i);
                   Found = true;
                   break; // This will break the loop if the target value is found in the array.
                }
        }

        if(Found == false){
            System.out.println("Target value was not found in the arrayyyy");
        }

    }
}