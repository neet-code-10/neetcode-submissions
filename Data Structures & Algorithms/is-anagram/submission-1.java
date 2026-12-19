class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> m1 = new HashMap<>();
        Map<Character, Integer> m2 = new HashMap<>();

        if(s.length() != t.length()) return false;
        for(int i = 0; i < s.length(); i++){
            if(!m1.containsKey(s.charAt(i))){
                m1.put(s.charAt(i), 0);
            } else {
                m1.put(s.charAt(i), m1.get(s.charAt(i)) + 1);
            }
            if(!m2.containsKey(t.charAt(i))){
                m2.put(t.charAt(i), 0);
            } else {
                m2.put(t.charAt(i), m2.get(t.charAt(i)) + 1);
            }
        }
        return m1.equals(m2);
    }
}
