// package Arrays;

// public class LargestinArray {
//     public static void main(String[] args){
//         int arr[] ={100,30,80,50,90,20,30,120,30,150};
//         int max=arr[0];

//         for(int i=0; i<arr.length; i++){
//             if (arr[i]>max){
//                 max = arr[i];
//             }
//         }
//         System.out.println("The largest number in the array is:"+max);
// }
// }






// using Function

package Arrays;

public class LargestinArray {
    public static void main(String[] args){
        int arr[] ={100,30,80,50,90,20,30,120,30,150};
        int max=arr[0];

        largestElement(arr, max);

        
}

static void largestElement(int[] arr, int max){
    for(int i=0; i<arr.length; i++){
            if (arr[i]>max){
                max = arr[i];
            }
        }
        System.out.println("The largest number in the array is:"+max);
}
}