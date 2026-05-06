package leetCode_prblms;
class gameOfLcm{
    static int index=0;
    static void generate(int[][] arr,int[] temp,int pos,int n){
        if(pos==4)
        {
            for (int i = 0; i < n; i++) {
                arr[index][i]=temp[i];
                
            }
            index++;
            return;
        }
        for (int i = 0; i <n; i++) {
            temp[pos]=i;
            generate(arr, temp, pos+1, n);
        }

    }
    static void lcm(int n){
        int[][] group_lcm=new int[n<<n][4];
        int[] temp=new int[4];
        generate(group_lcm, temp, 0, 4);
        int maxLCM=0;
       for (int[] ele : group_lcm) {
            int LCM=1;
       
            for (int j = 0; j < ele.length-1; j++) {
                
                if(ele[j]%ele[j+1]==0 && (ele[j]>0)){
                    LCM=ele[j];
                }
                else
                LCM*=ele[j];
            }
            if(LCM>maxLCM)
            maxLCM=LCM;
        }
        System.out.println(maxLCM);
        
    }
    public static void main(String args[]){
        int n=4;
        lcm(n);
    }
}