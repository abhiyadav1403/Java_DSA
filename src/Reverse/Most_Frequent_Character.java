package Reverse;

public class Most_Frequent_Character {
    public char getMaxOccureningChar(String str) {
        int [] freq = new int[26];

//        travses over string and update their frequency accordinly
        for(int i =0; i< str.length(); i++){
            char currChar = str.charAt(i);
            freq[currChar - 'a']++;

        }
        int maxFreq =-1;
        char ans = 'a';

//        traverse over the freq array and get the hihest freq wala element
        for(int i =0; i<26; i++){
            if(freq[i]>maxFreq){
                maxFreq = freq[i];
                ans = (char)(i+'a');
            }
        }
        return ans;
    }
}
