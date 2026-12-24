class Solution {

    public String encode(List<String> strs) {
        // this is O(n^2) because every string concat will run n times. use StringBuilder
        // String encodedWords = "";
        // for(String s : strs){
        //     encodedWords = encodedWords + s.length() + "#" + s;
        // }
        // return encodedWords;
        
        //this is O(n)
        StringBuilder sb = new StringBuilder();
        for(String s : strs){
            //concat via StringBuilder append function and use any delimeter
            //target output string will look like: this#is#an#example#
            sb.append(s.length()).append('#').append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> decodedStrings = new ArrayList<>();
        int i = 0;
        while(i < str.length()){
            //find position of #
            int delimiter = str.indexOf("#", i);
            //cut index i to position of # (the word since the position of # is not included)
            String prefix = str.substring(i, delimiter);
            int wordSize = Integer.parseInt(prefix);
            String decodedWord = str.substring(delimiter + 1, delimiter + 1 + wordSize);
            decodedStrings.add(decodedWord);
            //move i to beginning of next word
            i = delimiter + 1 + wordSize;
        }

        return decodedStrings;
    }
}
