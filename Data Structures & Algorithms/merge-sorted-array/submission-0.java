class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int cur1 = m-1;
        int cur2 = n-1;
        int insert = m+n-1;

        while(insert  >= 0){
            int comp1 = cur1>=0?nums1[cur1]:Integer.MIN_VALUE;
            int comp2 = cur2>=0?nums2[cur2]:Integer.MIN_VALUE;
            if(comp1>comp2){
                nums1[insert] = nums1[cur1];
                cur1--;
            } else {
                nums1[insert] = nums2[cur2];
                cur2--;
            }
            insert--;
        }
    }
}