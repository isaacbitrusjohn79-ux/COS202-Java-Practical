public class PalindromicNumbers {

    // Checks whether a number is a palindrome
    public static boolean isPalindrome(int n) {

        int original = n;
        int reversed = 0;

        while (n > 0) {
            int digit = n % 10;
            reversed = reversed * 10 + digit;
            n = n / 10;
        }

        return original == reversed;
    }

    public static void main(String[] args) {

        System.out.println("PALINDROMIC NUMBERS FROM 100 TO 999");
        System.out.println("-----------------------------------");

        for (int number = 100; number <= 999; number++) {

            if (isPalindrome(number)) {
                System.out.print(number + " ");
            }
        }

        System.out.println();
    }
}