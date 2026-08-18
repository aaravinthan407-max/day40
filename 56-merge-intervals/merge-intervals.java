class Solution {
    public int[][] merge(int[][] intervals) {
        if (intervals.length == 0) return intervals;

        int biggestNumber = 0;
        for (int[] interval : intervals) {
            for (int num : interval) {
                if (num > biggestNumber) biggestNumber = num;
            }
        }

        int scaledSize = biggestNumber * 2 + 2;
        boolean[] array = new boolean[scaledSize];

        for (int[] interval : intervals) {
            int start = interval[0] * 2;
            int end = interval[1] * 2;
            for (int i = start; i <= end; i++) {
                array[i] = true;
            }
        }

        List<int[]> result = new ArrayList<>();
        boolean isMerging = false;
        int startIndex = 0;

        for (int i = 0; i < scaledSize; i++) {
            if (isMerging) {
                if (!array[i]) {
                    result.add(new int[]{startIndex / 2, (i - 1) / 2});
                    isMerging = false;
                }
            } else {
                if (array[i]) {
                    isMerging = true;
                    startIndex = i;
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}