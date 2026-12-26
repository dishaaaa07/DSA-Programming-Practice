/*
 * Problem Name: Running Sum of 1d Array
 * Platform: LeetCode
 * Problem Number: 1480
 * Difficulty: Easy
 * Problem Link:
 * https://leetcode.com/problems/running-sum-of-1d-array/
 * Topic: Array
 */

public class runningsum1darray {
     public int[] runningSum(int[] nums) {
        for(int i=0; i<nums.length; i++)
        {
            if(i>0)
            {
                nums[i]=nums[i-1]+nums[i];
            }
        }
        return nums;
    }
    
}