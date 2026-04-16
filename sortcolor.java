import java.util.*;
public class sortcolor{
    public static void main(String[] args) {
        int[]arr={1,0,2,1,2,0,1};
        System.out.println("Before sorting:"+Arrays.toString(arr));
        sort(arr);
        System.out.println(" After sorting:"+Arrays.toString(arr));


    }
    public static void   sort(int[]arr){
        int low=0,mid=0,high=arr.length-1;
        while ( mid<=high) {
           
        if(arr[mid]==0){
            swap(arr,low,mid);
            low++;
            mid++;
        }
        else if(arr[mid]==1){
             
            mid++;
        }
        else{
            swap(arr, mid, high);
            high--;
        }
    }

    }
    private static  void swap(int[]arr,int l,int r){
        int temp=arr[l];
        arr[l]=arr[r];
        arr[r]=temp;

    }
}