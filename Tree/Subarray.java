import java.util.*;

public class Subarray {
    public static void main(String args[]){
           Scanner sc=new Scanner(System.in);
           int n=sc.nextInt();
           int[] nums=new int[n];
           for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
           }
           int k=sc.nextInt();
           int result=longestSubarray(nums,k);
           System.out.println(result);
           sc.close();
    }
    public static int longestSubarray(int nums[],int k){
               int start=0;
               int end=0;
               int sum=0;
               int maxLen=0;
               while(end<nums.length){
                sum+=nums[end];
                while(sum>k){
                    sum-=nums[start];
                    start++;
                }
                if(sum==k){
                    maxLen=Math.max(maxLen,end-start+1);
                }
                end++;
            }
            return maxLen;
        }
    }









              
