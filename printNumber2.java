public class printNumber2 {

    static void printNumbers2(int n){
        if(n<=0){
            return;
        }
        else {
            printNumbers2(n-1);
            System.out.println(" "+n);
        }

    }

    public static void main(String args[]){
        printNumbers2(5);
    }
    
}
