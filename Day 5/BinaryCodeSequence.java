/*
 Question 4: Binary Code Sequence

 Theme: Inside Binary Code

 In a binary sequence of numbers from 0 to n, some numbers are missing.
 Your task is to find the missing number to fix the code.

 Input: nums = [3, 0, 1]
 Output: 2

 Explanation:
 The sequence should be [0, 1, 2, 3], so the missing number is 2.
*/

public class BinaryCodeSequence {
    public static int missingNumber(int[] nums) {
        int n = nums.length;
        int total = n * (n + 1) / 2; // sum of 0..n
        int sum = 0;
        
        for (int num : nums) {
            sum += num;               // sum of given numbers
        }
        
        return total - sum;           // missing number
    }

    public static void main(String[] args) {
        int[] nums = {3, 0, 1};
        int result = missingNumber(nums);
        System.out.println("Missing Number: " + result);
    }
}
