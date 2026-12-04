package leetcode75;

public class SearchIn2DMatrix {

    public static void main(String ar[]) {
        SearchIn2DMatrix unit = new SearchIn2DMatrix();
        //int matrix[][] = {{1,3,5,7}, {10,11,16,20}, {23,30,34,60}};
        int matrix[][] = {{1, 1}, {2, 2}};
        int target = 0;
        System.out.print("Target number " + target + " present in matrix " + unit.searchMatrix(matrix, target));
    }

    private Pair pair;
    private boolean finalResult;

    public boolean searchMatrix(int[][] matrix, int target) {
        if (matrix.length == 1 && matrix[0].length == 1) {
            return matrix[0][0] == target ? true : false;
        } else if (matrix.length == 1 && matrix[0].length > 1) {
            findElementRowWise(matrix, 0, target);
        } else if (matrix.length > 1 && matrix[0].length == 1) {
            findElementColumnWise(matrix, target);
            return pair == null ? false : pair.result;
        } else {
            findElementColumnWise(matrix, target);
            boolean result = pair.result;
            if (result) {
                return true;
            } else {
                findElementRowWise(matrix, pair.rowIndex, target);
            }
        }
        return finalResult;
    }

    private void findElementRowWise(int[][] matrix, int rowIndex, int target) {
        performRowWiseSearch(0, matrix[rowIndex].length - 1, target, matrix, rowIndex);
    }

    private void performRowWiseSearch(int startIndex, int endIndex, int target,
                                      int matrix[][], int rowIndex) {
        int midIndex = (startIndex + endIndex) / 2;
        if (matrix[rowIndex][midIndex] == target) {
            finalResult = true;
        } else {
            if (midIndex + 1 < matrix[rowIndex].length && target > matrix[rowIndex][midIndex] && startIndex < midIndex + 1) {
                performRowWiseSearch(midIndex + 1, endIndex, target, matrix, rowIndex);
            } else if (midIndex - 1 >= 0 && target < matrix[rowIndex][midIndex] && midIndex - 1 >= startIndex) {
                performRowWiseSearch(startIndex, midIndex - 1, target, matrix, rowIndex);
            }
        }
    }

    private void findElementColumnWise(int matrix[][], int target) {
        performColumnWiseSearch(0, matrix.length - 1, target, matrix);
    }

    private void performColumnWiseSearch(int startIndex, int endIndex, int target, int matrix[][]) {
        int midIndex = (startIndex + endIndex) / 2;
        if (matrix[midIndex][0] == target) {
            pair = new Pair(true, midIndex);
        } else {
            if (target > matrix[midIndex][0]) {
                if (midIndex + 1 < matrix.length) {
                    if (target > matrix[midIndex][0] && target < matrix[midIndex + 1][0]) {
                        pair = new Pair(false, midIndex);
                    } else {
                        performColumnWiseSearch(midIndex + 1, endIndex, target, matrix);
                    }
                }
            } else {
                if (midIndex - 1 >= 0) {
                    if (target < matrix[midIndex][0] && target > matrix[midIndex - 1][0]) {
                        pair = new Pair(false, midIndex - 1);
                    } else {
                        performColumnWiseSearch(startIndex, midIndex - 1, target, matrix);
                    }
                }
            }
        }
    }

    class Pair {
        boolean result;
        int rowIndex;

        Pair(boolean result, int rowIndex) {
            this.result = result;
            this.rowIndex = rowIndex;
        }
    }
}
