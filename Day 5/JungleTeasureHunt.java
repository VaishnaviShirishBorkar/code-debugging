/*
 Question 1: Jungle Treasure Hunt

 Theme: Jungle Safari

 You are exploring a dense jungle. Hidden treasures are marked by numbers on a map array nums.
 The wise jungle elder tells you that exactly two treasures sum up to the sacred number target.
 Find the indices of the two treasures.

 Input: nums = [2, 7, 11, 15], target = 9
 Output: [0, 1]

 Constraints:
 - Exactly one solution exists.
 - You cannot use the same treasure twice.
*/


public class JungleTeasureHunt 
{
    public static int[] findTreasures(int[] nums, int target) 
    {
        for (int i = 0; i < nums.length; i++) 
        {
            for (int j = i + 1; j < nums.length; j++) 
            {
                if (nums[i] + nums[j] == target) 
                {
                    return new int[] {i, j};
                }
            }
        }
        return new int[] {}; // no solution (but as per question, always one solution)
    }

    public static void main(String[] args) 
    {
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] result = findTreasures(nums, target);
        System.out.println("Treasure indices: [" + result[0] + ", " + result[1] + "]");
    }
}
