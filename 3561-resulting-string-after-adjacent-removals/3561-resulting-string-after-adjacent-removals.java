class Solution {
    public String resultingString(String s) {
        Stack<Character> stck=new Stack<>();
        for(char c:s.toCharArray()){
            if(!stck.isEmpty()){
                int diff=Math.abs(stck.peek()-c);
                if (diff==1 || diff==25){
                    stck.pop();
                    continue;
                }
            }
            stck.add(c);
        }
        StringBuffer sb=new StringBuffer("");
        for(char c:stck){
            sb.append(c);
        }
        return sb.toString();
    }
}