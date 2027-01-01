package Binary_Search;

public class Row_With_Maximum {

    static int getFirstIndex(int[][] arr,int rowIndex ){
        int totalRow = arr.length;
        int totalCol = arr[0].length;
        int target =1;
        int ans =-1;
//        handling case where there is no 1 inside the row

        if(arr[rowIndex][totalCol -1] == 0){
//            it means there  is no 1 inside this row
            return totalCol;
        }
        else{
//            1 exist inside the row
            int s =0;

            int e =  totalCol -1;
            while(s <=e){
                int mid = s + (e-s)/2;
                if(arr[rowIndex][mid] == 1){
//                    move to right
                    s = mid +1;
                }
                else{
//                    ==1 wala case
                    ans = mid;
//                    move to left
                    e = mid -1;

                }
            }
        }
        return ans;
    }
    public int rowWithMaxOnes(int[][] mat){
        int totalRow = mat.length;
        int totalCol = mat[0].length;
        int maxi = -1;
        int maxOneWaliRowIndex = -1;
//        move to each row and for each row
//        find the first occurence
//        using the F,O, will calculate the count of 1's
//        update the maxi variable or the ans index variable basis on that
        for(int row=0; row<totalRow; row++){

//             for each row, find F,O
            int firstOccIndex = getFirstIndex(mat, row);
//            calculate number of 1's in this row
            int oneCount = totalCol - firstOccIndex;
//            update maxi or ans index variable basis on count
            if(oneCount !=0 && oneCount > maxi){
//                ho skta hai ki current row hi answer ho
                maxi= oneCount;
                maxOneWaliRowIndex = row;
            }
        }
        return maxOneWaliRowIndex;
    }

    public static void main(String[] args) {
        int[][] mat = {
                {0,0,0,0,0,1,1},
                {1,1,1,1,1,1,1},
                {0,0,0,0,0,0,0},

        };
        int target = 1;
        Row_With_Maximum row = new Row_With_Maximum();
        System.out.println(row.rowWithMaxOnes(mat));

    }
}
