public class ContainerWater 
{
    public static int maxArea(int[] height) 
    {
        int left = 0, right = height.length - 1;
        int maxArea = 0;

        while (left < right) 
        {
            int width = right - left;
            int containerHeight = Math.min(height[left], height[right]);
            int area = width * containerHeight;
            maxArea = Math.max(maxArea, area);
            if (height[left] < height[right]) 
            {
                left++;
            } 
            else 
            {
                right--;
            }
        }
        return maxArea;
    }

    public static void main(String[] args) 
    {
        int[] height = {1,8,6,2,5,4,8,3,7};
        System.out.println("Max Water: " + maxArea(height)); // Output: 49
    }
}
