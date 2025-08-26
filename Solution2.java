import java.util.*;
public class Solution2{
         public static void main(String args[]){
            Scanner sc =new Scanner(System.in);
            int t=sc.nextInt();
            while(t-- >0){
                int n=sc.nextInt();
                int[] arr= new int[n];
            
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();

        }
        Solution sol=new Solution();
        int result=sol.getSecondLargest(arr);

        System.out.println(result);
         }
         sc.close();
}
}
class Solution{
    public int getSecondLargest(int[] arr){
        if(arr.length<2) return -1;
        int largest=Integer.MIN_VALUE;
        int secondLargest=Integer.MIN_VALUE;
        for(int num:arr){
            if(num>largest){
                secondLargest=largest;
                largest=num;
            }else if(num>secondLargest && num<largest){
                secondLargest=num;
            }
        }
        return (secondLargest==Integer.MIN_VALUE) ? -1:secondLargest;
    }
}