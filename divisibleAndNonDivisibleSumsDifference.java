class Solution {
    public int differenceOfSums(int n, int m) {
        int x = 0;

        for (int i = 1; i <= n; i++) {
            if (i % m != 0) {
                x += i;
            }
        }

        for (int j = 1; j <= n; j++) {
            if (j % m == 0) {
                x -= j;
            }
        }

        return x;
    }
}
