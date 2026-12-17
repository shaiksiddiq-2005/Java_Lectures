package Arrays;

public class ReverseofArray{
    public static void main(String[] args){
        int arr[] = {10,20,30,40,50,60};

        int a = 0;
        int b= arr.length-1;

        while(a<b){
            int temp= arr[a];

            arr[a]= arr[b];
            arr[b] = temp;

            a++;
            b--;
        }

        for(int i=0; i<=arr.length-1; i++){
            System.out.println(arr[i]);
        }

    }
}