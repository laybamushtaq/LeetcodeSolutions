class Solution {
    public int divide(int dividend, int divisor) {
        long x = Math.abs((long) dividend);
        long d = Math.abs((long) divisor);
        long y = 0;

        while (x >= d) {
            long temp = d;
            long count = 1;

            // Find the largest amount we can subtract
            while (x >= temp + temp) {
                temp += temp;
                count += count;
            }

            // Subtract and update the quotient
            x -= temp;
            y += count;
        }

        if ((dividend < 0) ^ (divisor < 0)) {
            y = -y;
        }

        if (y > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }

        return (int) y;
    }
}