class Solution {

    public static List<Integer> nextSmallerLeft(int[] arr){

        List<Integer> left = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();
        int n = arr.length;

        for(int i=0; i<n; i++){

            while(!stack.isEmpty() && arr[i] <= arr[stack.peek()]){
                stack.pop();
            }

            if(stack.isEmpty()) left.add(-1);
            else left.add(stack.peek());

            stack.push(i);
        }

        return left;
    }

    public static List<Integer> nextSmallerRight(int[] arr){

        List<Integer> right = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();
        int n = arr.length;

        for(int i=n-1; i>=0; i--){

            while(!stack.isEmpty() && arr[i] <= arr[stack.peek()]){
                stack.pop();
            }

            if(stack.isEmpty()) right.add(arr.length);
            else right.add(stack.peek());

            stack.push(i);
        }

        Collections.reverse(right);
        return right;
    }

    public static int getMaxArea(int arr[]){

        List<Integer> left = nextSmallerLeft(arr);
        List<Integer> right = nextSmallerRight(arr);
        int n = arr.length;

        int[] width = new int[n];
        int maxArea = 0;

        for(int i=0; i<n; i++){
            width[i] = right.get(i) - left.get(i) - 1;
            maxArea = Math.max(maxArea,arr[i]*width[i]);
        }

        return maxArea;
    }

    public int maximalRectangle(char[][] matrix) {
        
        int rows = matrix.length, cols = matrix[0].length;
        int[][] mat = new int[rows][cols];



        for(int i=0; i<cols; i++){
            for(int j=0; j<rows; j++){
                if(j==0) {
                    mat[j][i] = matrix[j][i] -'0';
                    continue;
                }
                if(matrix[j][i] == '0') continue;
                mat[j][i] = mat[j-1][i] + 1;  
            }
        }

        int maxArea = 0;

        for(int i=0; i<rows; i++){
            maxArea = Math.max(maxArea, getMaxArea(mat[i]));
        }

        return maxArea;
    }
}