import java.math.BigInteger;

public class GCD {

    //Greatest Common Devisor // hcf
    

    static int gcd(int a,int b){ // using loop + o(min(a,b));
        int min =Math.min(a, b);
        while (min>0) {
            if(a%min==0 && b%min==0) return min;
            min--;
        }
        return -1;
    }

    static int gcdBuiltIn(int a,int b){ //inbuilt function

        return BigInteger.valueOf(a).gcd(BigInteger.valueOf(b)).intValue();
    }


    static int gcdRec(int a,int b){ // using recuri
            if(a==0) return b;
            return gcd(b%a, a);
    }

    public static void main(String[] args) {
        System.out.println(gcd(20, 28));
        System.out.println(gcdBuiltIn(1212124310, 12345634 ));


        System.out.println(gcdRec(9, 12));;
    }
}
