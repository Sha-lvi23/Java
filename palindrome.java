import java.util.Scanner;

public class palindrome {

    public static boolean palindrome_Check(String str,int start,int end){
        if(start>=end){
            return true;
        }

        if(str.charAt(start)!=str.charAt(end)){
            return false;

        }

        return palindrome_Check(str,start+1,end-1);



    }

    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter a substring");
        String str=sc.nextLine();
        sc.close();

        if(palindrome_Check(str,0,str.length()-1)){
            System.out.println(str + "is a Plindrome.");
        }else{
            System.out.println(str + "is not a palindrome.");
        }
    }
    
}
