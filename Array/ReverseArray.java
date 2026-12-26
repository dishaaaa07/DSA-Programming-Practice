/*
Problem Name: Reverse an Array
Platform: GeeksforGeeks
Problem Number: N/A
Difficulty: Easy
Problem Link: https://www.geeksforgeeks.org/problems/reverse-an-array/1
*/

public class ReverseArray {
    public void reverseArray(int arr[]) {
        int left=0;
        int right=arr.length-1;
        while(left<right)
        {
            int t=arr[left];
            arr[left]=arr[right];
            arr[right]=t;
            left++;
            right--;
        }
    }
}
