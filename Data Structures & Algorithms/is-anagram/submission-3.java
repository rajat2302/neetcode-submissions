class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!= t.length()) return false;
        Hashtable<Character, Integer> ht = new Hashtable<>();
        for(int i = 0; i < s.length(); i++){
            if(!ht.containsKey(s.charAt(i))){
                ht.put(s.charAt(i), 1);
            } else {
                ht.put(s.charAt(i), ht.get(s.charAt(i))+1);
            }
        }
        for(int i = 0; i < t.length(); i++){
            if(!ht.containsKey(t.charAt(i)) || ht.get(t.charAt(i)) == 0){
                return false;
            } else {
                ht.put(t.charAt(i), ht.get(t.charAt(i))-1);
            }
        }
        return true;
    }
}
