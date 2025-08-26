import java.util.Scanner;
public class Array{
    public static void analyzeArray(int[] arr,int key){
        int greaterCount=0,smallerCount=0,divisibleCount=0;
        for(int num:arr){
            if(num>key) greaterCount++;
          else  if(num<key) smallerCount++;
            if(num%key==0) divisibleCount++;
        }
        System.out.println(greaterCount);
        System.out.println(smallerCount);
        System.out.println(divisibleCount);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
            int key=sc.nextInt();
            sc.close();
            analyzeArray(arr,key);
        }
    }


    
