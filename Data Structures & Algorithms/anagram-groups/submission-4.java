class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            String key = characterCount(s);
            map.computeIfAbsent(key, k -> new ArrayList<String>()).add(s); 
        }

        return new ArrayList<>(map.values());
    }

    private String characterCount(String s) {
        int[] c_count = new int[26];

        for (char c : s.toCharArray()) {
            c_count[c-'a']++;
        }

        

        return Arrays.toString(c_count);
    }
}
