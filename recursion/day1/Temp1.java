import java.util.Scanner;

public class Temp1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        print(num);


    }

    static void print(int n){
        if(n==0)return;


        System.out.print(n+" ");
        print(n-1);
        if(n!=1)System.out.print(n+" ");
        

    }
}