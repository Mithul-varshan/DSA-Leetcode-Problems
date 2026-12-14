class Solution {
    public String reverseVowels(String s) {
        StringBuilder sb = new StringBuilder();
        int left =0;
        int right = s.length()-1;
        String vowels = "aeiouAEIOU";
        for(int i=0;i<s.length();i++){
            sb.append(s.charAt(i));
        }
        while(left <= right){
            char ch = sb.charAt(left);
            char ch2 = sb.charAt(right);
            if (vowels.indexOf(ch) == -1) {
                left++;
            }
            else if (vowels.indexOf(ch2) == -1) {
                right--;
            }
            else {
                char temp = sb.charAt(left);

                sb.setCharAt(left, sb.charAt(right));
                sb.setCharAt(right, temp);

                left++;
                right--;
            }
        }
        return sb.toString();
    }
}