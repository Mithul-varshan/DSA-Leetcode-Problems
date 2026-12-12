class Solution {
    public char[][] rotateTheBox(char[][] boxGrid) {
        int m = boxGrid.length;
        int n = boxGrid[0].length;
        for(int i=0;i<m;i++){
            for(int j=n-2;j>=0;j--){
                while(boxGrid[i][j+1] == '.' && boxGrid[i][j] == '#') {
                    boxGrid[i][j+1] = '#';
                    boxGrid[i][j] = '.';
                    if(j < n-2) j++;
                    else break;
                }
            }
        }
        char[][] res = new char[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                res[i][j] = boxGrid[m-j-1][i];
            }
        }
        return res;

    }
}