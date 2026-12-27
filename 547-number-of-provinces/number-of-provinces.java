class Solution {
    public int findCircleNum(int[][] arr) {
        int n = arr.length;
        boolean[] vis=new boolean[n];
        int cnt = 0;
        for (int i=0;i<n;i++) {
            if (!vis[i]) {
                cnt++;
                dfs(i,arr,vis);
            }
        }
        return cnt;
    }
    private void dfs(int node, int[][] arr, boolean[] vis) {
        vis[node] = true;
        for (int nbr=0; nbr<arr.length; nbr++) {
            if(arr[node][nbr] == 1 && !vis[nbr]) {
                dfs(nbr,arr,vis);
            }
        }
    }
}