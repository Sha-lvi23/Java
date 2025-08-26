public class sumOfArray {

    public static int sum_Of_Array(int n,int arr[]){
        if(n<=0) return 0;
         
           

        
        return arr[n-1]+sum_Of_Array(n-1,arr);


         

    }
    public static void main(String args[]){
        int[] arr={2,3,4,5,6};
        int sum=sum_Of_Array(arr.length,arr);
        System.out.println("Sum of array Elements: "+ sum);
    }
}