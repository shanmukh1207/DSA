import java.util.*;

public class dp {

    public static int climbingStairs2(int n,int[] dp){

	
	// base cases
           if(n == 0){
	return 1;
}
	if(n == 1 || n == 2){
	return n;
}

dp[n] = climbingStairs2(n-1,dp)+climbingStairs2(n-2,dp);

return dp[n];


}


    public static int climbingStairs(int n){
	int dp[] = new int[n+1];
	
	if(n<=1){
	dp[1] =1;
return 1;
}
if(n == 2){
dp[2] = 2;

}

for(int i = 3;i<=n;i++){
dp[i] = dp[i-1]+dp[i-2];
}

return dp[n];
}


    public static int Fib3(int n) {
        if (n <= 1) {
            return n;
        }

        int prev1 = 1;
        int prev2 = 0;

        int curr;

        for (int i = 2; i <= n; i++) {
            curr = prev1 + prev2;

            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }

    public static int Fib2(int n){
	int dp[] = new int [n+1];
	Arrays.fill(dp,-1);
	
	dp[0] = 0;
	if(n >= 1){
dp[1] = 1;
}

for (int i = 2;i<=n;i++){
	dp[i] = dp[i-1]+dp[i-2];
}

return dp[n];
}

    public static int Fib1(int n, int[] dp) {

        // base case
        if (n <= 1) {
            return n;
        }

        if (dp[n] != -1) {
            return dp[n];
        }

        dp[n] = Fib1(n - 1, dp) + Fib1(n - 2,dp);

        return dp[n];

    }

    public static void main(String args[]) {
        int n = 4;
         int dp[] = new int[n + 1];
        // Arrays.fill(dp, -1);

        //  System.out.println(Fib3(n));

        System.out.println(climbingStairs2(n,dp));


    }
}
