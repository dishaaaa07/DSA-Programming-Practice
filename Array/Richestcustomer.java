/*
 * Problem Name: Richest Customer Wealth
 * Platform: LeetCode
 * Problem Number: 1672
 * Difficulty: Easy
 * Problem Link:
 * https://leetcode.com/problems/richest-customer-wealth/
 * Topic: Array, 2D Array
 */
public class Richestcustomer {
       public int maximumWealth(int[][] accounts) {
        int s1=0;
        for(int i=0;i<accounts.length;i++)
        { 
          int s=0;
          for(int j=0;j<accounts[i].length;j++)
          {
             s=accounts[i][j]+s;
          }
          if(s1<s)
          {
            s1=s;
          }
        }
        return s1;
    }
}
