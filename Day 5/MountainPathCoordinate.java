/*
 Question 5: Mountain Path Coordinate

 Theme: Mountain Hiking / GPS

 A mountain path's GPS coordinates have been rotated. Given an array "nums" representing
 these coordinates and a "target" location, find the index to safely guide hikers.

 Input: nums = [4, 5, 6, 7, 0, 1, 2], target = 0
 Output: 4

 Explanation:
 The rotated path array has the coordinates [4,5,6,7,0,1,2]. The target location 0
 is at index 4.
*/


public class MountainPathCoordinate {
    public static int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;  // target found
            }

            // left half is sorted
            if (nums[left] <= nums[mid]) {
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1; // target is in left half
                } else {
                    left = mid + 1;  // target is in right half
                }
            } 
            // right half is sorted
            else {
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;  // target is in right half
                } else {
                    right = mid - 1; // target is in left half
                }
            }
        }

        return -1; // target not found
    }

    public static void main(String[] args) {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;
        int result = search(nums, target);
        System.out.println("Target index: " + result);
    }
}
