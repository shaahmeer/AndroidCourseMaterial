package DSA_leetcode.Easy.Anagram;

import java.util.Arrays;
import java.util.Scanner;

public class AnaGram {
    public boolean isAnagram(String A,String B){

        if(A.length() != B.length()){
            return false;
        }
        char[] a = A.toString().toCharArray();
        char[] b = B.toString().toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        System.out.println(a);
        System.out.println(b);
        return Arrays.equals(a,b);

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String A = scanner.next();
        String B = scanner.next();
        AnaGram anaGram = new AnaGram();
        System.out.println(anaGram.isAnagram(A,B));

    }
}
