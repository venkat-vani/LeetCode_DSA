
import java.util.Stack;

class Solution {

    public int maximalRectangle(char[][] matrix) {

        int row = matrix.length;
        int col = matrix[0].length;

        int[] heights = new int[col];

        int maxArea = 0;

        // Traverse every row
        for (int i = 0; i < row; i++) {

            // Build histogram heights
            for (int j = 0; j < col; j++) {

                if (matrix[i][j] == '1') {
                    heights[j]++;
                } else {
                    heights[j] = 0;
                }
            }

            // Calculate largest rectangle in histogram
            int area = largestRectangleArea(heights);

            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }

    public int largestRectangleArea(int[] heights) {

        Stack<Integer> stack = new Stack<>();

        int n = heights.length;
        int maxArea = 0;

        for (int i = 0; i <= n; i++) {

            int currentHeight = (i == n) ? 0 : heights[i];

            while (!stack.isEmpty() &&
                   heights[stack.peek()] > currentHeight) {

                int height = heights[stack.pop()];

                int width;

                if (stack.isEmpty()) {
                    width = i;
                } else {
                    width = i - stack.peek() - 1;
                }

                int area = height * width;

                maxArea = Math.max(maxArea, area);
            }

            stack.push(i);
        }

        return maxArea;
    }
}
