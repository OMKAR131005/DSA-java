
class SolutionAlt {
    public int numberOfAlternatingGroups(int[] colors, int k) {
        boolean flag=false;
        int count=0;
        for(int i=0;i<colors.length;i++){
            flag=checkAlt(colors,i,k);
            if(flag){
                count++;
            }
        }
        return count;
    }

    public boolean checkAlt(int[]arr,int strin,int k){

        boolean flag=true;

        for(int i=strin;i<k+strin-1;i++){
            int index=(i%arr.length);
            int first=index;
            int second=(index+1)%arr.length;
            if(arr[first]==arr[second]){
                flag =false;
            }

        }
        return flag;
    }
}