class Solution {
    public int maxVowels(String s, int k) {
        int count=0;
        for(int i=0;i<k;i++){
            if(isvowel(s.charAt(i))){
                count++;
            }
        }
        int max=count;
        for(int i=k;i<s.length();i++){
            if(isvowel(s.charAt(i-k)))count--;
            if(isvowel(s.charAt(i)))count++;
            max=Math.max(max,count);
        }
        return max;
    }
    public boolean isvowel(char a){
        if(a=='a' ||a =='e' ||a=='i'||a=='o' ||a=='u'){
            return true;
        }
        return false;
    }
}