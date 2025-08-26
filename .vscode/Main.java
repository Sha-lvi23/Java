import java.util.Scanner;

public class Main {
    
    public static String sum(String s) {
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                StringBuilder sb = new StringBuilder();
                sb.append(s.charAt(i));
                int j = i + 1;
                
                while (j < s.length() && Character.isDigit(s.charAt(j))) {
                    sb.append(s.charAt(j));
                    j++;
                }
                
                int num = Integer.parseInt(sb.toString());
                sum += num;
                i = j - 1; // Move index to the last digit processed
            }
        }
        return String.valueOf(sum);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an alphanumeric string: ");
        String input = sc.nextLine();
        sc.close();

        System.out.println("Sum of numbers in the string: " + sum(input));
    }
}

    

