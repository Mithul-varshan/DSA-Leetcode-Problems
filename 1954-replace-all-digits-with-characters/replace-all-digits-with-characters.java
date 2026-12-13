class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int digit = ch - '0';
                char ch2 = s.charAt(i-1);
                ch2+=digit;
                sb.append(ch2);
            }
            else sb.append(ch);
        }
        return sb.toString();
    }
}