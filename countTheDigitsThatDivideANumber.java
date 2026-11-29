class Solution {
    public int countDigits(int num) {
        String n = String.valueOf(num);
        int x = 0;
        for (int i = 0; i <n.length(); i++){
            if ((num%(n.charAt(i) -'0'))==0){
                x++;
            }
        } return x;
    }
}