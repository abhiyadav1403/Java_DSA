package Binary_Search;

public class Nearly_Sorted_Array {
    public int findElementNearlySorted(int [] arr, int k){
        int n= arr.length;
        int s =0;
        int e = n-1;
        while(s <=e){
            int mid = s +(e-s)/2;
            if(mid -1 >=0 && arr[mid-1] == k){
                return mid -1;
            }
            if(arr[mid] == k){
                return mid;
            }
            if(mid +1 < n && arr[mid] == k){
                return mid +1;
            }

            if (k > arr[mid]){
//                move to right
                s = mid+1;
            }
            else{
//                move to left
                e = mid-1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int arr [] = {1,2,3,4,6,7,98};
        int k =4;
        Nearly_Sorted_Array ns = new Nearly_Sorted_Array();
        System.out.println(ns.findElementNearlySorted(arr,k));

    }
}
