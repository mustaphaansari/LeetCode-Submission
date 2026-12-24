public class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;
        if (n == 0) {
            return new int[0][0];
        }

        Arrays.sort(intervals, (a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        List<int[]> res = new ArrayList<>();
        int start = intervals[0][0];
        int end = intervals[0][1];

        for (int i = 1; i < n; i++) {
            int s = intervals[i][0];
            int e = intervals[i][1];

            if (end >= s) { // overlap
                end = Math.max(end, e);
                continue;
            }

            // push
            res.add(new int[]{start, end});
            start = s;
            end = e;
        }

        res.add(new int[]{start, end});
        return res.toArray(new int[res.size()][]);
    }
}