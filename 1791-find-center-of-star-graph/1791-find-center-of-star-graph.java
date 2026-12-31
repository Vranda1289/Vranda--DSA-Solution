class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i[] : edges){
            map.put(i[0], map.getOrDefault(i[0],0)+1);
            map.put(i[1], map.getOrDefault(i[1],0)+1);
        }

        int max = 0;
        int ans = 0;

        for(int i : map.keySet()){
            int freq = map.get(i);

            if(freq > max){
                max = freq;
                ans = i;
            }
        }

        return ans;
    }
}