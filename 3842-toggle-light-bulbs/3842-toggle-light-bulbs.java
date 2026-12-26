class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        HashSet<Integer> hm = new HashSet<>();

        for (int i = 0; i < bulbs.size(); i++) {

            int num = bulbs.get(i);

            if (!hm.contains(num)) {
                hm.add(num);
            } else {
                hm.remove(num);
            }
        }

        List<Integer> ans = new ArrayList<>(hm);

        Collections.sort(ans);

        return ans;
    }
}