public class subsequences {
    public static void printSubsequences(String input,String output){
        //Base case
        if(input.isEmpty()){
            System.out.println(output);
            return;
        }

        //including first char

        printSubsequences(input.substring(1),output+input.charAt(0));
        //not including
        printSubsequences(input.substring(1),output);
    }

    public static void main(String args[]){
        String input="abc";
        printSubsequences(input,"");
    }
}
