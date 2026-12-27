package Binary_Search;

public class Search_Rotated_Sorted_Array {

        static int findPivot(int [] arr){
            int n = arr.length;
            int s = 0;
            int e = n-1;
            int ans= -1;
            if(arr[s]< arr[e]){
                return -1;
            }
            while(s<=e){
                int mid = s + (e-s)/2;
                if(arr[mid]<= arr[n-1]){
                    e = mid -1;

                }
                else{
                    ans = mid;
                    s = mid +1;
                }
            }
            return ans;
        }

        static int binarySearch(int nums [], int s, int e, int target){
            int n = nums.length;
            while(s <= e){
                int mid = s + (e-s)/2;
                if(nums[mid]== target){
                    return mid;
                }
                else if(target > nums[mid]){
                    s = mid +1;
                }
                else {

                    e = mid -1;
                }
            }
            return -1;
        }
        public int search(int[] nums, int target) {
            int pivotIndex = findPivot(nums);
            int n = nums.length;

            // if pivotIndex ==-1 , then array is already sorted
            if (pivotIndex ==-1){
                int ans = binarySearch(nums, 0, n-1, target);
                return ans;
            }
            else{
                // array is not sorted, array is rotated sorted

                // array can be divided into L1 and L2 wala

//           Indexs for L1 vala array ka part
                int startArray1 = 0;
                int endArray1 = pivotIndex;

                if(target >= nums[startArray1] && target <= nums[endArray1]){
                    int ans = binarySearch(nums, startArray1, endArray1, target);
                    return ans;
                }

                //  Indexs for L2 wala array ka part
                int startArray2 = pivotIndex + 1;
                int endArray2 = n -1;

                if(target >= nums[startArray2] && target <= nums[endArray2]){
                    int ans = binarySearch(nums, startArray2, endArray2, target);
                    return ans;
                }
            }
            return -1;

        }
    }

