import java.util.Scanner;
public class Main{
    public static String sum(String s){
        int n=s.length();
        int sum=0;
        for(int i=0;i<n;i++){
            if(Character.isDigit(s.charAt(i))){
                StringBuilder sb=new StringBuilder();
                sb.append(s.charAt(i));
                int j=i+1;
                while(j<n && Character.isDigit(s.charAt(j))){
                    sb.append(s.charAt(j));
                    j++;

                }
                int num=Integer.parseInt(sb.toString());
                sum+=num;
                i=j-1;
            }
        }
        return String.valueOf(sum);
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String input=sc.nextLine();
        sc.close();
        System.out.println(sum(input));
    }
}