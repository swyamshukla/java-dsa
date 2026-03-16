public class Fibbo {

       static int fibbo(int a,int b,int count){
            if(count==0) return a;
            System.out.println(a);
            return fibbo(b, a+b, --count);
        }

        static int fibboR(int n){
            if(n<=1) return n;
            return fibboR(n-1)+fibboR(n-2);

        }

    



    public static void main(String[] args) {
        // System.out.println(fibbo(0, 1, 10));;

        System.out.println(fibboR(6));
    }
}
