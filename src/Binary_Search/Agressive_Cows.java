package Binary_Search;

import java.util.Arrays;

public class Agressive_Cows {

    static boolean isValidAns(int stalls[], int k, int mindistance){
//        brute force
        int cowCount = 1;
        int lastPosition =0;

        for(int i =0; i<stalls.length; i++){

//            current cow ko current position pe tabhi place karpunga
//            jab current cow aur previous cow ka distance
//            >= mindistance ho
            if(stalls[i] - stalls[lastPosition] >= mindistance){
//                can place safely
                cowCount++;
//                kyuki new cow place ho chuki hai
//                iska matlb last position ko update karna hoga
                lastPosition = i;
                if(cowCount == k){
//                    iska matlb ap sari cow place kar chuke hai
                    return true;
                }

            }
        }
        return false;
    }
    public int AggressiveCow(int stalls[], int k){
        Arrays.sort(stalls);
        int n = stalls.length;
        int s = 0;
        int e = stalls[n-1] - stalls[0];
        int ans = -1;

        while(s <=e ){
            int mid = s + (e-s)/2;
            if(isValidAns(stalls, k, mid)){
//                humme ek possible solution mil gaya
//                Ans ko store karenge
//                move to right
                ans = mid;
                s = mid + 1;
            }
            else{
//                mid ke sath there is no arrangement to place cow
//                move to left
                e = mid -1;
            }
        }
        return ans;
    }
}
