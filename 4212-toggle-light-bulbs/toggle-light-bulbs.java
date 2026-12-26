class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulb) {
        HashMap<Integer,Integer> map = new HashMap<>();
        ArrayList<Integer> ans = new ArrayList<>();
        for(int arr: bulb){
            map.put(arr,map.getOrDefault(arr,0)+1);
        }
        for(int num : map.keySet()){
            if(map.get(num)%2!=0){
                ans.add(num);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}