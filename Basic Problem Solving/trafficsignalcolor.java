/*
 * Problem Name: Design a Traffic Light System
 * Platform: LeetCode
 * Problem Number: 3894
 * Difficulty: Easy
 * Problem Link: https://leetcode.com/problems/design-a-traffic-light-system/
 */

public class trafficsignalcolor {
    public String trafficSignal(int timer) {
        if(timer == 0)
        {
            return "Green";
        }
        else if(timer == 30)
        {
            return "Orange";
        }
        else if(timer > 30 && timer<= 90)
        {
            return "Red";
        }

        return "Invalid";
    }
}
