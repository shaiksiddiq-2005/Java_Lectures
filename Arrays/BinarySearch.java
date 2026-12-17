package Arrays;

public class BinarySearch{
    public static void main(String[] args){
        int arr[] = {10,20,30,40,50,60,70,80,90};

        int target =90;

        int low =0;
        int high= arr.length-1;

        int index = Search(arr, target, low, high);
        System.out.println("Element found at index:"+index);

        
    }

    public static int Search(int arr[], int target, int low, int high){
        while(low <=high){

            int mid = (low+high)/2;

            if(arr[mid]==target){
                return mid;
            }
            else if(arr[mid]<= target){
                low = mid +1;
            }
            else if(arr[mid]>= target){
                high = mid -1;
            }
           
        }
        return -1;

    }
}
