class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int can =0;
        int m =flowerbed.length;
        for(int i=0;i<m;i++){
            if(flowerbed[i]==1) continue;
            if(i==0 ){
                if((i+1<m && flowerbed[i+1]==0) || i+1==m){
                    can++;
                    flowerbed[i]=1;
                }
            }else if(i==m-1){
                if(i-1>=0 && flowerbed[i-1]==0){
                    can++;
                    flowerbed[i]=1;
                }
            }else{
                if(flowerbed[i-1]==0 && flowerbed[i+1]==0){
                    can++;
                    flowerbed[i]=1;
                }
            }
        }
        return can>=n? true: false;
    }
}