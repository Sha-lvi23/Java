public class TOH {

    public static void tower_Of_Hanoi(int n,char source,char destination,char auxiliary){
        if(n==0) return;
          
            tower_Of_Hanoi(n-1,source,auxiliary,destination);
            System.out.println("Move a disk "+n+"from rod"+source+"to rod"+destination);
            tower_Of_Hanoi(n-1,auxiliary,destination,source);

            
          
    }

    public static void main(String args[]){
        int n=3;
        tower_Of_Hanoi(n,'A','B','C');
    }
    
}
