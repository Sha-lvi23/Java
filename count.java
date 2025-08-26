public class count {

   static  int count=0;
    static int countDigits(long n){
        if(n>0){ count++;

        countDigits(n/10);
        }

        return count;

    }
    public static void main(String args[]){
        long n=98755;
        System.out.println(countDigits(n));
    }
    
}
