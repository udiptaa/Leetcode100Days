
//Leetcode problem 9 pallindrom 

public class Day1 {

    public static void main(String[] args) {
        int x = 121;
        System.out.println(isPalindrome(x));

    }

    // class Solution {
    public static boolean isPalindrome(int x) {  //leetcode pr dalne waqt static word hata dna hai
        if (x < 0) {
            return false;
        }
        int n = x;
        int rev = 0;
        while (n > 0) {
            int d = n % 10;
            rev = rev * 10 + d;
            n = n / 10;
        }
        if (rev == x) {
            return true;
        } else {
            return false;
        }
    }
}
// }
