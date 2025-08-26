public class sumofDigits {

     static int sum_Of_Digit(int n){

        if(n==0) return 0;

        return (n%10 + sum_Of_Digit(n/10));

    }
    public static void main(String[] args){
        int num=12345;
        int result=sum_Of_Digit(num);
        System.out.println("Sum of Digit in "+num+ " is the " + result);
    }
    
}
