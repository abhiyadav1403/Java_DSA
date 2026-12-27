//package Binary_Search;
//
//public class Painter_Partition_Problem {
//    static boolean isValidSolution(int boards[], int k, int maxLength){
//
//        int painterCount = 1;
//        int painterLength = 0;
//        for(int i =0; i<boards.length; i++){
//            if(painterCount + boards[i] <= maxLength){
//                painterLength = painterLength + boards[i];
//            }
//            else{
//                painterLength=0;
//                painterCount++;
//                if(painterCount > k || boards[i] > maxLength){
//                    return false;
//                }
//                else{
//                    painterLength = painterLength +  boards[i];
//                }
//            }
//        }
//        return true;
//    }
//    public int minTime(int[] boards, int k){
//        int sum =0;
//        for(int i = 0; i<= boards.length; i++){
//            sum = sum + boards[i];
//        }
//        int s = 0;
//        int e = sum;
//        int ans =-1;
//
//        while(s <= e){
//            int mid = s + (e - s)/2;
//            if(isValidSolution(boards, k ,mid)){
//                ans = mid;
//                e = mid - 1;
//            }
//            else{
//                s =  mid + 1;
//            }
//        }
//        return ans;
//    }
//
//    public static void main(String[] args) {
//        int arr []= {5, 10, 30, 20, 10};
//        int k = 3;
//        Painter_Partition_Problem p = new Painter_Partition_Problem();
//        int answer = p.minTime(arr, k);
//
//        System.out.println("Minimum maximum length: " + answer);
//
//    }
//
//}
package Binary_Search;

public class Painter_Partition_Problem {

    static boolean isValidSolution(int boards[], int k, int maxLength) {
        int painterCount = 1;
        int painterLength = 0;

        for (int i = 0; i < boards.length; i++) {
            if (painterLength + boards[i] <= maxLength) {
                painterLength += boards[i];
            } else {
                painterCount++;
                painterLength = boards[i];

                if (painterCount > k || boards[i] > maxLength) {
                    return false;
                }
            }
        }

        return true;
    }

    public int minTime(int boards[], int k) {
        int sum = 0;
        int largestBoard = 0;

        for (int i = 0; i < boards.length; i++) {
            sum += boards[i];
            largestBoard = Math.max(largestBoard, boards[i]);
        }

        int s = largestBoard;
        int e = sum;
        int ans = -1;

        while (s <= e) {
            int mid = s + (e - s) / 2;

            if (isValidSolution(boards, k, mid)) {
                ans = mid;
                e = mid - 1; // Try a smaller maximum length
            } else {
                s = mid + 1; // Need a larger maximum length
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {5, 10, 30, 20, 10};
        int k = 3;

        Painter_Partition_Problem p = new Painter_Partition_Problem();
        int answer = p.minTime(arr, k);

        System.out.println("Minimum maximum length: " + answer);
    }
}