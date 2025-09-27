/*
 Question 3: Volcanic Energy Mining

 Theme: Volcanic Island / Adventure

 You are mining energy crystals inside a volcanic island. Each segment has a gain or loss value.
 Your task is to find the maximum total energy you can collect by mining a contiguous segment of crystals.

 Input: nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
 Output: 6

 Explanation:
 The maximum energy is collected from the subarray [4, -1,]()
*/

public class VolcanicEnergyMining {
    public static int maxEnergy(int[] nums) {
        int maxSoFar = nums[0];     // best energy found so far
        int currentSum = nums[0];   // current segment sum

        for (int i = 1; i < nums.length; i++) {
            // extend current segment or start new one
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSoFar = Math.max(maxSoFar, currentSum);
        }
        return maxSoFar;
    }

    public static void main(String[] args) {
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int result = maxEnergy(nums);
        System.out.println("Maximum Energy Collected: " + result);
    }
}
