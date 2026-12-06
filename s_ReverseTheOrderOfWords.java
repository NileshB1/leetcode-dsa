package dsa.interview.mc;

public class s_ReverseTheOrderOfWords {
    public static void main(String[] args) {
        String s = "the sky is blue";
        String str = reverseWords(s);
        System.out.println("Reversed string is: " + str);
    }

    public static String reverseWords(String s) {
        s = s.trim();
        String[] arr = s.split("\s+");
        //System.out.println(arr[0]);
        String str = "";
        for(int i=arr.length-1; i>=0; i--) {
            String tmp = arr[i].trim();
            //System.out.println("Current arr is: " + arr[i]);
            str = str + tmp + " ";
        }
        return str.trim();
    }
}
