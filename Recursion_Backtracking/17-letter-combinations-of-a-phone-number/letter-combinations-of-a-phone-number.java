class Solution {
    public List<String> letterCombinations(String digits) {
        ArrayList<String>result = new ArrayList<>();
        if(digits.length()==0){
            return result;
        }

        String [] map = {
            "", "","abc" ,"def","ghi","jkl","mno","pqrs","tuv","wxyz"
        };
        StringBuilder curr = new StringBuilder();
        lettercombination(0,digits,curr,result,map);
        return result;
    }
    public void lettercombination(int index,String digits,StringBuilder curr,ArrayList<String>result,String[]map){
        if(index==digits.length()){
            result.add(curr.toString());
            return;
        }
        String letters = map[digits.charAt(index)-'0'];
        for(int i=0; i<letters.length();i++){
            curr.append(letters.charAt(i));
            lettercombination(index+1,digits,curr,result,map);
            curr.deleteCharAt(curr.length()-1);
        }
    }
}