import problems.PalindromeNumber;


public class Main {
    public static void main(String[] args) {
         PalindromeNumber solver = new PalindromeNumber();
          int[] tests = {121, -121, 171, 111, 5677};
          
          for (int t : tests) {
             System.out.println  ( t + ">" + solver.isPalindrome(t));
          }

    }
}
