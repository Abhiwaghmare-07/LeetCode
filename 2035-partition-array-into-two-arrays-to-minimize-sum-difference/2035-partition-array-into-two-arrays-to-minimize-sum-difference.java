import java.util.*;

class Solution {
    public int minimumDifference(int[] nums) {
        int totalLen = nums.length;
        int n = totalLen / 2;
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        List<List<Integer>> leftSums = new ArrayList<>();
        List<List<Integer>> rightSums = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            leftSums.add(new ArrayList<>());
            rightSums.add(new ArrayList<>());
        }

        generateSums(nums, 0, n, 0, 0, leftSums);
        generateSums(nums, n, totalLen, 0, 0, rightSums);

        for (int i = 0; i <= n; i++) {
            Collections.sort(rightSums.get(i));
        }

        int minDiff = Integer.MAX_VALUE;

        for (int k = 0; k <= n; k++) {
            List<Integer> leftList = leftSums.get(k);
            List<Integer> rightList = rightSums.get(n - k);

            for (int a : leftList) {
                int target = (totalSum / 2) - a;
                int idx = Collections.binarySearch(rightList, target);

                if (idx >= 0) {
                    int b = rightList.get(idx);
                    minDiff = Math.min(minDiff, Math.abs(totalSum - 2 * (a + b)));
                } else {
                    int insertPos = -idx - 1;
                    if (insertPos < rightList.size()) {
                        int b = rightList.get(insertPos);
                        minDiff = Math.min(minDiff, Math.abs(totalSum - 2 * (a + b)));
                    }
                    if (insertPos > 0) {
                        int b = rightList.get(insertPos - 1);
                        minDiff = Math.min(minDiff, Math.abs(totalSum - 2 * (a + b)));
                    }
                }
            }
        }

        return minDiff;
    }

    private void generateSums(int[] nums, int idx, int end, int count, int currentSum, List<List<Integer>> sumsByCount) {
        if (idx == end) {
            sumsByCount.get(count).add(currentSum);
            return;
        }
        generateSums(nums, idx + 1, end, count + 1, currentSum + nums[idx], sumsByCount);
        generateSums(nums, idx + 1, end, count, currentSum, sumsByCount);
    }
}
