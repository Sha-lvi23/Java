import java.util.*;
class Solution{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of items");
        int n=sc.nextInt();

        int[] val=new int[n];
        int[] wt=new int[n];

        System.out.println("Enter the values of the items");
        for(int i=0;i<n;i++){
            val[i]=sc.nextInt();
        }
        System.out.println("Enter the weights of the items");
        for(int i=0;i<n;i++){
            wt[i]=sc.nextInt();
        }
        System.out.print("Enter the capacity of the knapsack");
        int capacity=sc.nextInt();

        Solution solution=new Solution();
        double maxValue=solution.getMaxValue(val,wt,capacity);

        System.out.println("The maximum value in knapsack=%.6f\n"+maxValue);
        scanner.close();
    }
    public double getMaxValue(int[] val,int[] wt,int[] capacity){
        int n=val.length;
        Items[] items=new Items[n];
        for(int i=0;i<n;i++){
            item[i]=new Items(val[i],wt[i],)
        }

    }
}