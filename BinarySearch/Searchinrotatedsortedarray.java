package BinarySearch;

public class Searchinrotatedsortedarray {
   
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            // Step 1: Check karo ki Left half sorted hai ya nahi
            if (nums[left] <= nums[mid]) {
                // Kya target is sorted left range mein aata hai?
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } 
            // Step 2: Warna Right half pakka sorted hoga
            else {
                // Kya target is sorted right range mein aata hai?
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }
}
    

