class Solution {
    public String convert(String s, int numRows) {

        if(numRows == 1 || s.length() == 1) return s;

        StringBuilder[] pattern = new StringBuilder[numRows];

        for(int row=0; row<numRows; row++){
            pattern[row] = new StringBuilder(); // each sb[] per row
        }

        // initially set -dirrection to avoid trapping in  unwanted direction reverse(line 19) as currRow==0 ini.
        int currRow=0, direction=-1; 

        for(char c : s.toCharArray()){

            pattern[currRow].append(c);

            // switch directions when we hit top(0) or bottom(numRows)
            if(currRow == 0 || currRow == numRows -1) direction = -direction; 

            currRow += direction;
        }

        StringBuilder ans = new StringBuilder();
        for(StringBuilder sb : pattern){
            ans.append(sb);
        }

        return ans.toString();
    }
}