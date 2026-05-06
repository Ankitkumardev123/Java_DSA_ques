package recursion_problem;

public class towerOfHonai {
    static void towerOfHonai(int n,String src,String help,String dest){
        if(n==1)
        {
        System.out.println("Transfer "+n+" From "+src+" to "+dest);
        return;
        }
        towerOfHonai(n-1, src, dest, help);
        System.out.println("Transfer "+n+" From "+src+" to "+dest);
        towerOfHonai(n-1, help, src, dest);
    }
    public static void main(String args[]){
        towerOfHonai(3,  "a", "b","c");
    }
}
