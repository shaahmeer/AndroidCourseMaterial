package AndroidCourse.lesson5.homework.leetcode.runningnums.getConcatination;

import java.util.Arrays;
//
public class GetConcatenation {
    public int[] getConcatenation(int[] nums) {
        int[] n = new int[nums.length * 2];

        for(int i=0; i<nums.length; i++){
            n[i] += nums[i];
            n[i + nums.length] = nums[i];
            System.out.println(Arrays.toString(n));
        }

        return n;

    }

    public static void main(String[] args) {
        GetConcatenation getConcatenation = new GetConcatenation();
        getConcatenation.getConcatenation(new int[]{1,2,3});

    }
}
