class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        HashSet<Integer> x = new HashSet<>();
        HashSet<Integer> y = new HashSet<>();
        List<List<Integer>> z = new ArrayList<>();
        for (int i = 0; i < nums1.length; i++){
            x.add(nums1[i]);
        }
         for (int j = 0; j < nums2.length; j++){
            y.add(nums2[j]);
            if (x.contains(nums2[j])) {
            x.remove(nums2[j]);
            }
        }
        for (int l = 0; l < nums1.length; l++){
            if (y.contains(nums1[l])) {
            y.remove(nums1[l]);
            }
        }   
        z.add(new ArrayList<>(x));
        z.add(new ArrayList<>(y));
        return z;
    }
}
