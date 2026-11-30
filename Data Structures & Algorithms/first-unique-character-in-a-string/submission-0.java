class Solution {
    public int firstUniqChar(String s) {
        Map<Character,Integer> map = new HashMap<>();

        for(char ch : s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        char[] chararray = s.toCharArray();
        for(int i=0;i<chararray.length;i++){
            if(map.get(chararray[i])==1){
                return i;
            }
        }
        return -1;
    }
}
//n - length of string;
//n+ m - m is unique characters in string(map)