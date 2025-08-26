import java.util.*;



public class Palindrome {
    public static int longestPalindromeLength(String s1,String s2){
        HashMap<Character,Integer> freqMap=new HashMap<>();
          String combine=s1+s2;
          for(char ch:combine.toCharArray()){
                   freqMap.put(ch,freqMap.getOrDefault(ch,0)+1);

          }
          int length=0;
          boolean hasOdd=false;
          for(int freq:freqMap.values()){
            length+=(freq/2)*2;
            if(freq%2==1) hasOdd=true;
          }
          if(hasOdd) length++;
          return length;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s1=sc.next();
        String s2=sc.next();
        int maxLength=longestPalindromeLength(s1,s2);
        System.out.println(maxLength);
        sc.close();

    }
}
