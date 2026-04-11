import java.util.*;

public class PalindromeCheckerApp {

    public static boolean isPalindrome(String input) {

        String processed = input.toLowerCase().replaceAll("\\s+", "");

        Stack<Character> stack = new Stack<>();
        Queue<Character> queue = new LinkedList<>();

        for(char c : processed.toCharArray()){
            stack.push(c);
            queue.add(c);
        }

        while(!stack.isEmpty()){
            if(stack.pop() != queue.remove()){
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of strings to check:");
        int n = sc.nextInt();
        sc.nextLine();

        for(int i=1;i<=n;i++){

            System.out.println("Enter string:");
            String input = sc.nextLine();

            if(isPalindrome(input)){
                System.out.println("Palindrome");
            }else{
                System.out.println("Not Palindrome");
            }

        }

        sc.close();
    }
}