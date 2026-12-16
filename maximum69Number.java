class Solution {
    public int maximum69Number(int num) {
        StringBuilder x = new StringBuilder(Integer.toString(num));

        for (int i = 0; i < x.length(); i++) {
            if (x.charAt(i) == '6') {
                x.setCharAt(i, '9');
                break;
            }
        }

        return Integer.parseInt(x.toString());
    }
}