import java.util.Scanner;
import java.util.Stack;


public class validParanthesis {
    public boolean isValid(String s){
        Stack<Character> stack=new Stack<>();

        for(char c:s.toCharArray()){
            if(c=='(') stack.push(')');
           else if(c=='{') stack.push('}');
          else  if(c=='[') stack.push(']');
            else if(stack.isEmpty() || stack.pop()!=c) return false;
        }
        return stack.isEmpty();
    }

    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a string of paranthesis to check: ");
        String input=sc.nextLine();

        validParanthesis solution=new validParanthesis();
        boolean isValid=solution.isValid(input);
        if(isValid){
            System.out.println("input is valid");
            
        }else{
            System.out.println("not valid");
        }
        sc.close();
    }


    
}
