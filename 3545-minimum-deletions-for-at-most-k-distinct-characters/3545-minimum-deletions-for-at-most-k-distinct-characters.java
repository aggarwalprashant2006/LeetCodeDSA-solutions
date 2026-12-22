class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        if(map.size() <= k){
            return 0;
        }

        ArrayList<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);

        int ans = 0;
        int i = 0;

        while(list.size() - i > k){
            ans += list.get(i);
            i++;
        }

        return ans;
    }
}