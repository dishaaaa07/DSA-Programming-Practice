/*
Problem Name: Fibonacci Number
Platform: LeetCode
Problem Number: 509
Difficulty: Easy
Problem Link: https://leetcode.com/problems/fibonacci-number/
*/


public class Fibonaccinumber {
    // Approach 1: Iteration
// Time Complexity: O(n)
// Space Complexity: O(1)

public static int fibIterative(int n) {
    int firstTerm = 0;
    int secondTerm = 1;
    for (int i = 0; i < n; i++) {

        int nextTerm = firstTerm + secondTerm;

        firstTerm = secondTerm;
        secondTerm = nextTerm;
    }
    return firstTerm;
}
// Approach 2: Recursion
// Time Complexity: O(2^n)
// Space Complexity: O(n)
public static int fibRecursive(int n) {
    // Base Case
    if (n <= 1) {
        return n;
    }
    // Recursive Case
    return fibRecursive(n - 1) + fibRecursive(n - 2);
}
public static void main(String[] args) {
    int n = 4;
    System.out.println("Iterative Result: " + fibIterative(n));
    System.out.println("Recursive Result: " + fibRecursive(n));
}
}
