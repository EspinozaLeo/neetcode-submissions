class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> res = new HashMap<>();
        for(String s : strs){
            //create array for 26 letters (0 - 25 with 0 being 'a')
            int[] count = new int[26];
            for(char c : s.toCharArray()){
                //c - 'a' where 'a' is value 97 in java (E.g 'b' - 'a' = 1)
                //add 1 at computed index if letter is present in string
                count[c - 'a']++;
                //example: array for eat should be [1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0]
            }
            //turn array into a string to store as key in hash map
            String key = Arrays.toString(count);
            //if key not in hash map, add empty ArrayList
            res.putIfAbsent(key, new ArrayList<>());
            //retrieve ArrayList and add s to it
            res.get(key).add(s);
        }
        return new ArrayList<>(res.values());
    }
}