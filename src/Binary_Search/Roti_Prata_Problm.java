package Binary_Search;

public class Roti_Prata_Problm {

    static boolean isValidAns(int totalParatha, int cooks[], int totalCooks, int timeLimit) {

        int parathaCount = 0;
//        ek ek kar ke hr cook ke pass jayenge
        for(int i =0; i < cooks.length; i++){
            int currentCookRank = cooks[i];
            int timeTaken=0;
            int j =1;

//            currentcookRank -> R
//            1*R, 2*R, 3*R,--------------
//            cook karna start karwao
            while(timeTaken <= timeLimit){
                if(timeTaken + j * currentCookRank <= timeLimit){
//                    iska mtlb main ye prantha bana skta hu
                    timeTaken = timeTaken + j * currentCookRank;
                    parathaCount++;
                    j++;
                }
                else{
//                     iska mtlb current paratha timelimit k andar nhi ban skta hai
                    break;
                }
            }
//            jab ye loop khtm hota hai, toh ye i th cook jitne paranthe bana skta tha,
//            unko totalParathaCount me add kr chuka hota hai
            if(parathaCount >= totalParatha){
                return true;
            }
        }
        if(parathaCount >= totalParatha){
            return true;
        }
        else{
            return false;
        }

    }
    public int minTimeToCookPrata(int p, int cook [], int n){

//        p -> number of paratha to cook
//        n -> number of cooks

        int maxRank =-1;
        for(int i =0; i<cook.length; i++){
            if(cook[i] > maxRank){
                maxRank = cook[i];
            }
        }
        int s = 0;
//        R * (n*(n+1)/2) -> = maxRank, n -> number of prathas
        int e = maxRank *(p *(p+1)/2);

        int ans  =-1;

        while(s <= e){
            int mid = s + (e-s)/2;

            if(isValidAns(p,cook, n,mid)){
//                ans store
                ans = mid;
//                move to left
                e = mid -1;
            }
            else{
//                move to right
                s = mid +1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {

    }
}
