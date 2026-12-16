package Arrays;

public class arrayCreation {

    public static void  main(String[] args){
        int[] arr = {1,2,3,4,5};
        
        //System.out.println(arr); // It returns the reference of the array, not the elements of the array.

        changeArray(arr); // This will change the first element of the array to 100.
        for(int i=0; i<arr.length; i++){ // To return the elements of the array, we need to use a loop to iterate through the array and print each element.
        
            System.out.print(arr[i]+" ");
        }
    }

    static void changeArray(int[] arr){
        arr[0]=100; // This will change the first element of the array to 100.
    }    
}
