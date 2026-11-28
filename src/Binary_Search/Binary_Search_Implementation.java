package Binary_Search;

import javax.swing.plaf.basic.BasicFormattedTextFieldUI;

public class Binary_Search_Implementation {
    public int binarySearch(int[] arr, int target){
        int n = arr.length;
        int start  =0;
        int end  = n -1;
//        int mid = start + end /2;
        int mid = start + (end -start)/2;
        while(start <= end){
            if(arr[mid] == target){
//                value equal to target value
                return mid;
            }
            else if(arr[mid] < target){
//                right side of the middle
                start = mid +1;

            }
            else{
//                left side of the middle
                end = mid - 1;
            }
//            update the middle value
            mid = start + (end -start)/2;
        }
        return -1;
    }

    public static void main(String[] args) {
        int arr [] = {10, 20 , 40, 50, 60, 80};
        int target = 80;
        System.out.println(new Binary_Search_Implementation().binarySearch(arr,target));
    }
}
