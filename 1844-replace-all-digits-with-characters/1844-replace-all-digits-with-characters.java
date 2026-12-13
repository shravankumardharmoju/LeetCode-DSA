class Solution {
    char shift(char c,int x){
        return (char)((int)c+x);
    }
    public String replaceDigits(String s) {
        char[] c=s.toCharArray();
        for(int i=1;i<s.length();i+=2){
            c[i]=shift(c[i-1],c[i]-'0');
        }
        return new String(c);
    }
}