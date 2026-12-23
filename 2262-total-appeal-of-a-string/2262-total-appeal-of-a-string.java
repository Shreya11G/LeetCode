class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] ch = new int[26];
        Arrays.fill(ch,-1);
        long result =0;
        for(int i=0;i<n;i++){
            int chr= s.charAt(i)-'a';
            long leftStart = i - ch[chr];
            long rightEnd= n-i;
            result+=  leftStart * rightEnd;
            ch[chr]=i;
        }
        return result;
    }
}