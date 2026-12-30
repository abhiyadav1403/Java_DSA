package Binary_Search;

public class Search_2D_Matrix_Problem {

//    when next row value not sorted or greater the previouse element

    public boolean searchMatrix(int[][] matrix,int target){

        int totalRow = matrix.length;
        int totalCol = matrix[0].length;

        int row = 0;
        int col = totalCol-1;
        while(row <totalRow && col >=0){
            if(matrix[row][col] == target){
                return true;
            }
            else if(matrix[row][col] > target){
                col--;
            }
            else{
                row++;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int [][] matrix = {
                {1,3,6,8},
                {2,5,7,9},
                {3,4,8,10},
                {5,6,9,12},
        };
        int target = 6;
        Search_2D_Matrix s = new Search_2D_Matrix();
        System.out.println(s.searchMatrix(matrix,target));

    }
}
