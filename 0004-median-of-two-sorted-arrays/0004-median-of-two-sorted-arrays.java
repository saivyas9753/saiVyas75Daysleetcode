class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m=nums1.length;
        int n=nums2.length;
        int L=m+n;
        int merged []=new int [L];
       for (int i = 0; i < m; i++) {
            merged[i] = nums1[i];
        }

        // Copy arr2
        for (int i = 0; i < n; i++) {
            merged[m + i] = nums2[i];
        }
        Arrays.sort(merged);
        
        int M=((m+n)/2);
        
        if((m+n)%2==0)
            return((merged[M-1]+merged[M])/2.0);

        
        else
             return merged[M];



    }
}