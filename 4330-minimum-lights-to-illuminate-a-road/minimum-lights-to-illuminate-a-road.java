class Solution {
    public int minLights(int[] arr) {
        int n=arr.length;
        int[] diff=new int[n+1];
        for (int i = 0; i<n; i++) {
            if (arr[i] > 0) {
                int left = Math.max(0, i - arr[i]);
                int right = Math.min(n - 1, i + arr[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }
        int cnt = 0;
        int cover = 0;
        int skip = -1;
        for (int i = 0; i < n; i++) {
            cover += diff[i];
            if (cover == 0 && i > skip) {
                cnt++;
                skip = i + 2;
            }
        }
        return cnt;
    }
}