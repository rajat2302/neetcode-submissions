class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Hashtable<Integer, Integer> ht = new Hashtable<>();
        int i =0;
        for(i = 0; i < nums.length; i++){
            if(!ht.containsKey(nums[i])){
                ht.put(nums[i], 1);
            } else {
                ht.put(nums[i], ht.get(nums[i])+1);
            }
        }
        int[] ans = new int[k];
        for(i = 0; i < k; i++){
            int max = 0, maxKey = -1;
            for (Integer key : ht.keySet()) {
                if(ht.get(key) > max){
                    max = ht.get(key);
                    maxKey = key;
                }
            }
            ht.put(maxKey, 0);
            ans[i] = maxKey;
        }
        return ans;
    }
}
