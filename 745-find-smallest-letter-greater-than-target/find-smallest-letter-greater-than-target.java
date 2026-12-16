class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int low = 0;
        int high = letters.length-1;
        char ans = ' ';
        while(low <= high){
            int mid = (low + high) / 2;
            if (letters[mid] > target){
                 high = mid -1;
                 ans = letters[mid];
            }
            else low = mid + 1;
        }
        if( ans == ' ') return letters[0];
        return ans;
    }
}