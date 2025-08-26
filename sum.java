public class sum {

    static int sumOfNum(int n){
        if(n<=0) return n;

       return n+sumOfNum(n-1);
       
    }

    public static void main(String args[]){

       System.out.println(sumOfNum(20));
    }
    
}
