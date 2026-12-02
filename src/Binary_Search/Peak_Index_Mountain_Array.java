package Binary_Search;

public class Peak_Index_Mountain_Array {
    public Peak_Index_Mountain_Array() {
    }

    public int peakIndexInMountainArray(int[] arr) {
        int n = arr.length;
        int start = 0;
        int end = n-1;
        int ans = -1;
        while(start <= end){
            int mid = start + (end - start)/2;

            if(arr[mid] < arr[mid +1]){
//                main ascending order vale part me
//                iska matlb mai left part me hu
//                or mujhe pata ans right me hai

                start = mid + 1;
            }
            else {
//                arr[mid] > arr[mid +1 ]
//                iska matlab mai right part me hu
//                iska matlab mai ek potaisial solution pe khada hu
                ans = mid;
//                now i have to find final solutaion
                end = mid -1;
            }
        }
        return ans;

    }

    public static void main(String[] args) {
        int arr [] = { 1,3,5,4,2};

        Peak_Index_Mountain_Array solution = new Peak_Index_Mountain_Array();
        System.out.println(solution.peakIndexInMountainArray(arr)); // 2

    }
}
