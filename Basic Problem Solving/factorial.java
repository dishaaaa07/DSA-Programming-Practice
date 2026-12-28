/*
 * Problem Name: Factorial
 * Platform: GeeksforGeeks
 * Problem Number: 5739
 * Difficulty: Basic
 * Problem Link: https://www.geeksforgeeks.org/problems/factorial5739/1
 */

public class factorial
 {
    int fac(int n) {
        if(n<=1)
        {
            return 1;
        }
        return n*fac(n-1);
        
    }
}