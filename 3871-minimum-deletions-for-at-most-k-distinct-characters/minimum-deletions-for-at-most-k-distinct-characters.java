class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        List<Integer> ans = new ArrayList<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(int ele : map.values()){
            ans.add(ele);
        }
        int sum=0;
        Collections.sort(ans);
        for(int i=0;i<ans.size()-k;i++){
            sum+=ans.get(i);
        }
        return sum;
    }
}