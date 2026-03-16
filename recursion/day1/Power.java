public class Power {
    
// time complexity o(b) 


   static long power(long a,long b){

        if(b==0) return 1;

        return a * power(a, b-1);
    }


    public static void main(String[] args) {
        long a=2;
        long b=5;
        long result=power(a,b);
        System.out.printf("%d ^ %d is %d",a,b,result);
    }


}
