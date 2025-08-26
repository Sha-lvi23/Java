import java.util.*;

public class YearlyRainwaterStats {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] rainwater=new int[12];
        for(int i=0;i<12;i++){
            rainwater[i]=sc.nextInt();
        }
        int sum=0,min=rainwater[0],max=rainwater[0];
        int minMonth=1,maxMonth=1;
        for(int i=0;i<12;i++){
            sum+=rainwater[i];
            if(rainwater[i]<min){
                min=rainwater[i];
                minMonth=i+1;
            }
            if(rainwater[i]>max){
                max=rainwater[i];
                maxMonth=i+1;
            }
        }
        double average=(double)sum/12;
        System.out.println(sum);
        System.out.println(minMonth);
        System.out.println(maxMonth);
        System.out.println(String.format("%.2f",average));
       sc.close();

    }
}
