
public class jagged_array {
    static public void main(String args[]){
        int[][] Jagged=new int[3][];
        Jagged[0]=new int[1];
        Jagged[1]=new int[3];
        Jagged[2]=new int[5];
        for(int i=0;i<5;i++){
            Jagged[2][i]=i;
            if(i<3){
            Jagged[1][i]=i;
            }
             if(i<1){
            Jagged[0][i]=i;
            }
           
        }
        
        int size=1;
        for(int i=0;i<3;i++){
            System.out.print(i);
            System.out.print(":");
        
            for(int j=0;j<size;j++){
                System.out.print(Jagged[i][j]);
                System.out.print(',');
            }
            size+=2;
            System.out.println();
        }
    }
}
