public class power {

    static int power_Calculations(int n,int p){
        if(p==0) return 1;

        else 
        return n*power_Calculations(n,p-1);


    }
    public static void main(String[] args){
        int n=5;
        int p=2;
        System.out.println(power_Calculations(n,p));
    }

}