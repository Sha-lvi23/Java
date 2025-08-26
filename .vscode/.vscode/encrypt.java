import java.util.Scanner;

public class encrypt {
    public String encryptData(String s , int k){
        StringBuilder encrypted=new StringBuilder();
        k%=26;
        for(char c:s.toCharArray()){
            if(Character.isLetter(c)){
                char base=Character.isUpperCase(c) ? 'A' : 'a';
                char shifted=(char)(base+(c-base+k)%26);
                encrypted.append(shifted);
            }else{
                encrypted.append(c);
            }
        }
        return encrypted.toString();
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string to encrypt:");
        String input=sc.nextLine();
        System.out.println("Enter the shift value:");
        int shift=sc.nextInt();
        encrypt en=new encrypt();
        String result=en.encryptData(input, shift);
        System.out.println("Encrypted string: " + result);
        sc.close();
    }
}
