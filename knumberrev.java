

public class knumberrev {
 
    public static void main(String[] args) {
        int[]arr={3,5,1,2,6,7,8,7,1};
        int k=3;
        
        
        rev(arr, k);
        printarr(arr);
        
    }
    public static void rev(int[]arr,int k){
        int n=arr.length;
        for (int i = 0; i <n;i+=k){
            int left =i;
            int right =i+k-1;
            if ( right>n){
                right=n-1;
            }
            while ( left<right){
                int temp=arr[left];
                arr[left]=arr[right];
                arr[right]=temp;
                left++;
                right--;
            }
            
        }
    }
    public static void printarr(int[]arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if ( i<arr.length-1){
                System.out.print(" , ");

            }
                
            }
            System.out.println();

        
            
        }
    }
