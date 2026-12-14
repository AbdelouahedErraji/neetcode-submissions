class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        // HashMap<Character, Integer> smap = new HashMap<>();
        // HashMap<Character, Integer> tmap = new HashMap<>();

        // for (int i = 0; i < s.length(); i++) {
        //     smap.put(s.charAt(i), smap.get(s.charAt(i)) == null ? 1 : smap.get(s.charAt(i)) + 1);
        //     tmap.put(t.charAt(i), tmap.get(t.charAt(i)) == null ? 1 : tmap.get(t.charAt(i)) + 1);
        // }

        // if (smap.equals(tmap)) {
        //     return true;
        // }

        // return false;

        int count[] = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        for (int i = 0; i < 26; i++) {
            if (count[i] != 0) {
                return false;
            }
        }

        return true;
    }
}
