package DSA.TwoDArray;

public class PalindromChecks {
    public static boolean isPalindrome(int x) {

        // Negative numbers and numbers ending with 0 (except 0) are not palindromes
        System.out.println("x :"+x);
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            System.out.println("xxxxx");
            return false;
        }

        int reversedHalf = 0;

        while (x > reversedHalf) {
            reversedHalf = reversedHalf * 10 + x % 10;
            x = x / 10;
        }

        // For even digits: x == reversedHalf
        // For odd digits: x == reversedHalf / 10
        return x == reversedHalf || x == reversedHalf / 10;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome(121));   // true
        System.out.println(isPalindrome(-121));  // false
        System.out.println(isPalindrome(10));    // false
        System.out.println(isPalindrome(1221));  // true
    }
}
