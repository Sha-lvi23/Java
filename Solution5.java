import java.util.*;

public class Solution5 {
   public static void main(String args[]){
         Scanner sc=new Scanner(System.in);
         int n=sc.nextInt();
         int arr[]=new int[n];
         for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
         }
         sc.close();
         int maxDifference=calculateMaxdifference(arr);
            System.out.println(maxDifference);
   }
   private static int calculateMaxdifference(int[] arr) {
    Arrays.sort(arr);
         int n=arr.length;
         int sumLargest=0;
         int sumSmallest=0;
         for(int i=0;i<n/2;i++){
            sumLargest+=arr[i];
         }
         for(int i=n/2;i<n;i++){
            sumSmallest+=arr[i];
         }
         return Math.abs(sumLargest-sumSmallest);
   }
}