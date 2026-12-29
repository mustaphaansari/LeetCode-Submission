public class Solution {
    public static int[][] intervalIntersection(int[][] firstList, int[][] secondList) {

        int n = firstList.length;
        int m = secondList.length;
        int i = 0, j = 0;
        if (n == 0 && m == 0) {
            return new int[0][];
        }

        List<int[]> res = new ArrayList<>();

        while (i < n && j < m) {
            int start1 = firstList[i][0];
            int end1 = firstList[i][1];
            int start2 = secondList[j][0];
            int end2 = secondList[j][1];

            if (start1 <= start2) {
                if (end1 >= start2) {
                    int s = Math.max(start1, start2);
                    int e = Math.min(end1, end2);
                    res.add(new int[] { s, e });
                }
            } else {
                if (end2 >= start1) {
                    int s = Math.max(start1, start2);
                    int e = Math.min(end1, end2);

                    res.add(new int[] { s, e });
                }
            }
            if (end1 < end2) {
                i++;
            } else {
                j++;
            }
        }
        return res.toArray(new int[res.size()][]);

    }

    public static void main(String[] args) {
        int[][] a = new int[][] { { 0, 2 }, { 5, 10 }, { 13, 23 }, { 24, 25 } };
        int[][] b = new int[][] { { 1, 5 }, { 8, 12 }, { 15, 24 }, { 25, 26 } };

        System.out.println("Intersection in those two list: " + Arrays.deepToString(intervalIntersection(a, b)));
    }

}
