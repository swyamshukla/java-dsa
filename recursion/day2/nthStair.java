public class nthStair {
// using recursion and memorisation

    static int ways(int n,int[] dp){
        if(n<=1) return 1;

        if(dp[n] != -1) return dp[n];
        
        return dp[n] =dp[n-1] + dp[n-2];
    }

    public static void main(String[] args) {
        int n=1;
        int dp[] = new int[n+1];
  
        for(int i=0;i<dp.length;i++){
            dp[i]=-1;
        }
        
        System.out.println(ways(n,dp));
    }
}






// question :
/*
    there are nth stairs,
    a person standing on bottom wants to go nth stair
    person can climb either 1 or 2 steps at a time
     
*/ 


// public class nthStair {

//     static int ways(int n,int[] dp){
//         if(n<=1) return 1;
//         int left;
//         int right;
        
//         if(dp[n-1]!=-1) left = dp[n-1];
//         else{
//             left = ways(n-1,dp);
//             dp[n-1]=left;
//         }
        
//         if(dp[n-2]!=-1) right = dp[n-2];
//         else{
//             right = ways(n-2,dp);
//             dp[n-2]=right;
//         }
        
//         return left + right;
//     }


// }