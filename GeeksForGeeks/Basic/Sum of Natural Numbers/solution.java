import java.util.Scanner;

class GFG {
    int sum(int n){
        if(n==1)return 1;
        return n+sum(n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // code here
        GFG abj = new GFG();
        System.out.println(abj.sum(n));
    }
}