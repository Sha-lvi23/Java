public class permutations {
    //swap function to perform swapping of a characters with thier first char
    
  private static void swap(char[] chars,int i,int j){
    char temp=chars[i];
    chars[i]=chars[j];
    chars[j]=temp;

  }

  //recursive function 
  private static void permutations_of_Num(char[] chars,int currentIndex){
    if(currentIndex==chars.length-1){
          System.out.println(String.valueOf(chars));
    }
     
    for(int i=currentIndex;i<chars.length;i++){
             swap(chars,currentIndex,i);
             permutations_of_Num(chars,currentIndex+1);
             swap(chars,currentIndex,i);
    }
  }
 //to finad all permutations
  public static void findPermutations(String str){
    if(str==null || str.length()==0){
        return;
    }
    permutations_of_Num(str.toCharArray(),0);
  }
//main function
  public static void main(String args[]){
    String str="ABC";
    findPermutations(str);
  }






}
