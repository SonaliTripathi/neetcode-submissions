class Solution {
    public String convert(String s, int numRows) {
        StringBuilder res = new StringBuilder();

        if(numRows==1){
            return s;
        }

        for(int r=0;r<numRows;r++){
            int inc = (numRows-1)*2;
            for(int i=r;i<s.length();i+=inc){
                res.append(s.charAt(i));
                if(r>0 && r<numRows-1 && i+inc-(2*r)<s.length()){
                    res.append(s.charAt(i+inc-(2*r)));
                }
            }
        }
        System.out.println(res.toString());
        return res.toString();
        
    }
}

//1st loop - go from r=0 - r<numRows
//2. for rach row, i needs to get incremented by inc = (numsRows-1) *2 - append in res;
//3. inside this loop we need to check if r>0, r<numRows, and if i+inc-(2*r)<leng - append this index of s to res.
//4. return res;

//n
//n