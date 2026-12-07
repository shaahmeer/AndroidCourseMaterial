package DSA_leetcode.Medium.Array;

import java.lang.reflect.Array;
import java.util.Arrays;

/*
Given an integer array nums, return an array answer such that answer[i] is equal to the product of all the elements of nums except nums[i].

The product of any prefix or suffix of nums is guaranteed to fit in a 32-bit integer.

You must write an algorithm that runs in O(n) time and without using the division operation.



Example 1:

Input:
int[] nums = new int[]{1, 2, 3, 4};


Output: [24,12,8,6]
Example 2:

Input:
int[] nums = new int[]{-1, 1, 0, -3, 3};


Output: [0,0,9,0,0]

 */
public class Leet238 {
    public int[] productExceptSelf(int[] nums) {
        int[] arr = new int[nums.length];

        int left=1;

        for(int i = 1; i<nums.length;i++){
            arr[i] = left;
            left *= nums[i];
        }

        int right=1;
        for(int i =nums.length-1; i>=0; i--){
            arr[i] *= right;
            right *= nums[i];
        }

        return arr;
    }

    public static void main(String[] args) {
        Leet238 leet238 = new Leet238();
        int []array = new int[]{1,2,3,4};
        System.out.println(Arrays.toString(leet238.productExceptSelf(array)));

    }



}
