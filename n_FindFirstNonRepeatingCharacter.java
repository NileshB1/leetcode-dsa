package dsa.interview.mc;

import javax.naming.InsufficientResourcesException;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

//Find the first non-repeating character in a string.
//String = "asdfghdfgha" -> s
public class NonRepeatingCharacter {
    public static void main(String[] args) {
        String s = "asdfghdfgh";
        char ch = nonRepeatingCharacter(s);
        System.out.println("First non-repeating character is: " + ch);
        findDupliacte();
    }

    public static char nonRepeatingCharacter(String s) {
        Map<Character, Integer> map = new LinkedHashMap<>();
        char finalch = ' ';
        for(char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }

        for(Map.Entry<Character, Integer> entry: map.entrySet()) {
            if(entry.getValue()==1) {
                finalch = entry.getKey();
                break;
            }
        }
        return finalch;
    }

    public static void findDupliacte() {
        int[] arr = {1, 2, 3, 4, 2, 5, 3, 6, 1};
        Set<Integer> seen = new HashSet<>();
        for(int num: arr) {
            if(!seen.add(num)) {
                System.out.println("Duplicate element is: " + num);
            }
        }
    }
}
