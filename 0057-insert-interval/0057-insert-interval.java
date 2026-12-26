public class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int n = intervals.length;
        List<int[]> res = new ArrayList<>();
        boolean insert = false;
        
        for (int i = 0; i < n; i++) {
            int start = intervals[i][0];
            if (!insert && start >= newInterval[0]) {
                res.add(newInterval);
                insert = true;
            }
            res.add(intervals[i]);
        }

        if (!insert) {
            res.add(newInterval);
        }

        List<int[]> ans = new ArrayList<>();
        int start = res.get(0)[0];
        int end = res.get(0)[1];

        for (int i = 1; i < res.size(); i++) {
            int s = res.get(i)[0];
            int e = res.get(i)[1];

            if (end >= s) { // overlap
                end = Math.max(end, e);
                continue;
            }

            // push
            ans.add(new int[] { start, end });
            start = s;
            end = e;
        }

        ans.add(new int[] { start, end });
        return ans.toArray(new int[ans.size()][]);
    }
}