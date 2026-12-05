package dsa.interview.mc;

import java.util.ArrayList;
import java.util.List;

public class r_SequencialDigit {
    public static void main(String[] args) {
        int low = 1000, high = 5000;
        List<Integer> seqDigitList = sequentialDigit(low, high);
        System.out.println("Sequential digit list is: " + seqDigitList);
    }

    public static List<Integer> sequentialDigit(int low, int high) {
        String str = "123456789";
        List<Integer> seqDigitList = new ArrayList<>();
        for(int i=1; i <= 9; i++) {
            for(int j = 0; i+j <= 9; j++) {
                String tmpDigit = str.substring(j, i+j);
                int val = Integer.valueOf(tmpDigit);
                if(val >= low && val <= high) {
                    seqDigitList.add(val);
                }
            }
        }
        return seqDigitList;
    }
}
