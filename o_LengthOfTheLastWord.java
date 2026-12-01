package dsa.interview.mc;

public class LengthOfLastWord {
    public static void main(String[] args) {
        String s = " The   sky   is  blue    ";
        int len = lengthOfLastWord(s);
        System.out.println("The length of the last word is: " + len);
    }

    public static int lengthOfLastWord(String s) {
        int right = s.length() - 1, left = 0;
        while(right>=0 && s.charAt(right) == ' ') {
            right--;
        }
        left = right;

        while(left >=0 && s.charAt(left) != ' ') {
            left--;
        }
        return right - left;
    } //TC: O(n), SC: O(1)
}
