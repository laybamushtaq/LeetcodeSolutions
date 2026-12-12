class Solution {
    public int addDigits(int num) {
        String x = "";
        int y = 0;

        while (num > 9) {
            y = 0;
            x = Integer.toString(num);

            for (int i = 0; i < x.length(); i++) {
                y += x.charAt(i) - '0';
            }

            num = y;
        }

        return num;
    }
}