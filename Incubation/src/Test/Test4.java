package Test;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Test4 {

    public static void main(String[] args) {
       int arr[] = {1,1,4,2,3};
       int x = 5;
      int count =  minOperations(arr, x);
        System.out.println(count);

    }
    public static int minOperations(int[] nums, int x) {
        int total = 0;
        for (int n : nums) total += n;

        int target = total - x;
        if (target < 0) return -1;
        if (target == 0) return nums.length;

        int maxLen = -1;
        int curr = 0;
        int left = 0;
      //  {1,1,4,2,3};
        for (int right = 0; right < nums.length; right++) {
            curr += nums[right];

            while (curr > target && left <= right) {
                curr -= nums[left];
                left++;
            }

            if (curr == target) {
                maxLen = Math.max(maxLen, right - left + 1);
            }
        }

        return maxLen == -1 ? -1 : nums.length - maxLen;
    }
}

