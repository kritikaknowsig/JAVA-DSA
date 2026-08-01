package array;

import java.util.HashSet;

public class containsDupHash {
    public boolean containdups(int[] nums) {
        HashSet<Integer>set = new HashSet<>(); // make a hashset that'll stores unique elememts

        for (int i = 0; i < nums.length; i++) {
            if (set.contains(nums[i])) {
                return true;

            } else {
                set.add(nums[i]);
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int nums[] = {1,2,3,1};
        System.out.println(nums);
    }

}
