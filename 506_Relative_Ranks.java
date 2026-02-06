import java.util.Arrays;
class Solution {
    public String[] findRelativeRanks(int[] score) {
        String[] arr=new String[score.length];
        int[] temp=score.clone();
        Arrays.sort(temp);
        for(int i=0;i<score.length;i++){
            for(int j=temp.length-1;j>=0;j--){
                if(score[i]==temp[j]){
                    int rank=score.length-j;
                    if(rank==3){
                        arr[i]="Bronze Medal";
                    }else if(rank==2){
                        arr[i]="Silver Medal";
                    }else if(rank==1){
                        arr[i]="Gold Medal";
                    }else{
                        arr[i]=String.valueOf(rank);
                    }
                    break;
                }
            }
        }
        return arr;
    }
}
// i need to return sring arr
// of score.length size, 
// the 1st three will be gold, silver, bronze,  then 4 , 5, to n 
// first we will sort , then last 3 will be gold, silver, bronze, 
// 10 3 8 9 4
// 3 4 8 9 10 size=5 
// 1 2 3 4 5


