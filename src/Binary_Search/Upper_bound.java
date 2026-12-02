package Binary_Search;

public class Upper_bound {
    static int getUpperBound(int arr[], int target){
        int n = arr.length;
        int start  =0;
        int end = n -1;
        int ans = -1;
        while(start <= end){
            int mid = start + (end - start)/2;
            if(arr[mid] <= target){
//                move to right side
                start = mid +1;
            }
            else {
//                arr[mid] > target
//                ans store
                ans = mid;
//                move to left side
                end = mid -1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int arr [] ={10,20,30,40,50,60,70,80};
        int target = 34;
        int ans  = getUpperBound(arr,target);
        System.out.println("ans = "+ans);
    }
}
