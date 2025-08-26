import java.util.Scanner;

public class MaxNodesAtLevel {
    public static int countNode(int i) {
        return (int) Math.pow(2, i - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int i = scanner.nextInt();
        scanner.close();

        int result = countNode(i);
        System.out.println(result);
    }
}
