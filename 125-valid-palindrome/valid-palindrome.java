class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        String s2 = "";
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if((ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9')) s2+=ch; 
        }
        System.out.print(s2);
        int l = 0, r = s2.length()-1;
        while(l < r){
            if(s2.charAt(l) != s2.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }
}