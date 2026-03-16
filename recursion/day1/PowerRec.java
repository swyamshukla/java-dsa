public class PowerRec {
    
    // time complexity o(log(b))

    static long power(long a,long b){

        if(b==0) return 1;

        long half = power(a, b/2);
        if(b%2==0){
            return half*half;
        }
        else{
           return a*half*half;
        }
        
    }

    public static void main(String[] args) {
        
        System.out.println(power(2,10));
    }
}
