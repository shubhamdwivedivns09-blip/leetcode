class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        int[] flag = new int[nums.length];
        unique(ans,current,flag,nums);
        return ans;
    }
    public static void unique(List<List<Integer>> ans , List<Integer> current,
    int[] flag,int[] nums){
        if(current.size()==nums.length){
            ans.add(new ArrayList<>(current));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(flag[i]==1){
                continue;
            }
            if(i>0 && nums[i]==nums[i-1] && flag[i]==flag[i-1]){
                continue;
            }
            current.add(nums[i]);
            flag[i]=1;
            unique(ans,current,flag,nums);
            flag[i]=0;
            current.remove(current.size()-1);
        }
    }
}