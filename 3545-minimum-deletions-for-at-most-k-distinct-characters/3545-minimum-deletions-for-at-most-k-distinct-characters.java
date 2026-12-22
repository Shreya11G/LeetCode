class Solution {
    public int minDeletion(String s, int k) {
        int[] ch = new int[26];
        for(char a: s.toCharArray()){
            ch[a-'a']++;
        }
        int length =0;
        for(int i=0;i<26;i++){
            if(ch[i]>0){
                length++;
            }
        }
        Arrays.sort(ch);
        int ans =0;
        
            for(int i=0;i<26;i++){
                if(length >k && ch[i]>0){
                    ans+=ch[i];
                    length--;
                }
            }
            return ans;
        
    }
}