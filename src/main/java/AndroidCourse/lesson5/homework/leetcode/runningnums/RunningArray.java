package AndroidCourse.lesson5.homework.leetcode.runningnums;

import java.util.Arrays;
//
public class RunningArray {
    public int[] runningSum(int[] nums) {
        int[] sum1 = new int[nums.length];
        int total =0;
        for(int i=0; i< nums.length; i++){
            total += nums[i];
            sum1[i] = total;
            System.out.println(Arrays.toString(sum1));
      }
        return sum1;
    }
   public static void main(String[] args) {
        RunningArray runningArray = new RunningArray();
        runningArray.runningSum(new int[]{3,1,2,10,1});
    }
}
