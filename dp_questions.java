public class rod {

   public static int rodCutting(int[] length, int[] price, int rodLength) {
       int rl = rodLength;
       int n = price.length;
       // creating the dp matrix
       int[][] dp = new int[n + 1][rodLength + 1];

      

       for (int i = 1; i <= n; i++) {
           for (int j = 1; j <= rodLength; j++) {
               // checking
               if (j >= length[i - 1]) {
                   // include one
                   int inc = price[i - 1] + dp[i][j - length[i - 1]];

                   // exclude one
                   int exc = dp[i - 1][j];

                   dp[i][j] = Math.max(inc, exc);

               } else {
                   dp[i][j] = dp[i - 1][j];

               }
           }
       }

       return dp[n][rl];

   }

   public static void main(String args[]) {
       int[] length = { 1, 2, 3, 4 };
       int[] price = { 2, 5, 7, 8 };
       int rodLength = 4;
       System.out.println(rodCutting(length, price, rodLength));
   }
}










public class Recursion{

	public static int subSequence(String str1,String str2,int n, int m)){
//base case for recursion…
	if(n==0||m==0){
		return 0;
}



// cases if the last elements matches
if(str1.charAt(n-1) == str2.charAt(m-1)){
	return 1+subSequence(str1,str2,n-1,m-1);
}
// if last elements not matches we have two possibilites….
else{
int case1 = subSequence(str1,str2,n-1,m);
int case2 = subSequence(str1,str2,n,m-1);
return Math.max(case1,case2);
}

}
	public static void main(String args[]){
	String str1 = “abcde”;
	String str2 = “ace”;
	int n = str1.length();
	int m = str2.length();
	System.out.println(subSequence(str1,str2,n,m));
}
}

















import java.util.*;
public class MSS{
	public static int memo(String str1,String str2,int n,int m, int dp[][]){


//base case for recursion…
	if(n==0||m==0){
		return 0;
}


	// checking wether we found it previously or not
if(dp[n][m] != -1){
return dp[n][m];
}

// code
// if both are equal…
if(str1.charAt(n-1) == str2.charAt(m-1)){
	dp[n][m] = 1+ memo(str1,str2,n-1,m-1,dp);
return dp[n][m];
}
	// if both are not equal
	else{
	int case2 = memo(str1,str2,n-1,m,dp);
	int case1 = memo(str1,str2,n,m-1,dp);
	
	dp[n][m] =  (Math.max(case1,case2));
}

return dp[n][m];


}
public static void main(String args[]){
	String str1 = “abcde”;
	String str2 = “ace”;
	int n = str1.length();
	int m = str2.length();
	int dp[] []= new int [n+1][m+1];

	for(int i = 0;i<=n;i++{
	Arrays.fill(dp[i],-1);
}
	System.out.println(subSequence(str1,str2,n,m,dp));
}
}

public class Main{
	public static int tab(String str1,String str2){
int n = str1.length();
int m = str2.length();

	
	int dp[][] = new int[n+1][m+1];
	
	// no need for base case the base case if filled with 0 

	for(int i = 1;i<dp.length;i++){
	for(int j = 1;j<dp[i].length;j++){
	// if both matches
	if(str1.charAt(i-1) == str2.charAt(j-1)){
	dp[i][j] = 1+dp[i-1][j-1];

	}else{
dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
}
}
}

return dp[n][m];

}
	public static void main(String args[]){
		String str1 = “abcde”;
String str2 = “ace”;

System.out.println(tab(str1,str2));
	
}
}
