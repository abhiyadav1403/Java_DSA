package Binary_Search;

public class EKO_SPOJ_PROBLM {

    static boolean isValidAns(int [] trees, int m, int maxHeight) {
        long totalWoodCollected = 0;
        for (int i = 0; i < trees.length; i++) {
            if (trees[i] > maxHeight) {
//                iska mtlb, sawblade overall tree height se chotta hai
//                therefore, pakk kuch amount of wood dega katne pr
                long currentTreeWoodCollected = trees[i] - maxHeight;
                totalWoodCollected += currentTreeWoodCollected;

            }
        }
        if(totalWoodCollected > m){
            return true;
        }
        else {
            return false;
        }
    }


    public int maxSawHeight(int[] trees, int m){

        int n = trees.length;
        int s =0;
        int maxi =-1;
        for(int i= 0; i<n; i++){
            if(trees[i] > maxi){
                maxi = trees[i];
            }
        }
        int e = maxi;
        int ans = -1;
        while(s <= e){

            int mid = s + (e-s)/2;

            if(isValidAns(trees,m, mid)){
//                ans store
                ans = mid;
//                move to right
                s = mid + 1;
            }
            else{
                e = mid -1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int [] trees = {1,2,3,4,5,6,7,8,9,10};
        int maxHeight = 10;
        
    }
}
