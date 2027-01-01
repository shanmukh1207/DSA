public class DP{

	public static int longestSubString(String str1,String str2){
	int n = str1.length();
	int m = str2.length();
int ans  = 0; // to store the largest sub string…
	
	// creating table
	int dp[][] = new int [n+1][m+1];
	
// so in bottom down approach we have to fill the starting cells where when n      ==m == 0 then the lst = 0;
// but java fills 0 by default so no need !..

for(int i = 1;i<=n;i++){
	for(int j = 1;j<=m;j++){
	//checking choise
	if(str1.charAt(i-1) == str2.charAt(j-1)){
		dp[i][j]  = 1+dp[i-1][j-1];
		ans  = Math.max(ans,dp[i][j]);
	

}else{
	dp[i][j] = 0;
}
}
}
	
	return ans;
}

public static void main(String[] args){
	String str1 = “abcde”;
	String str2 = “abc”;
	System.out.println(longestSubString(str1,str2));
	
}

}









public class DP{

	public static boolean wildCard(String str1,String str2){
		int n = str1.length();
		int m = str2.length();
		
		boolean dp[][] = new boolean[n+1][m+1];//default fill false..
		
		//base cases
		dp[0][0] = true;
		for(int i = 1;i<=n;i++){
	dp[i][0] = false;
}
for(int j = 1;j<=m;j++){
	if (str2.charAt(j-1) == “*”){
dp[0][j] = dp[0][j-1];	
}else{
	dp[0][j] = false;
}
}

for(int i = 1;i<=n;i++){
	for(int j = 1;j<=m;j++){
if(str1.charAt(i-1) == str2.charAt(j-1)||str2.charAt(j-1) == “?”){
	dp[i][j] = dp[i-1][j-1];
}
else if(str2.charAt(j-1)==”*”){
	dp[i][j] = (dp[i-1][j]||dp[i][j-1]);
}else{
	dp[i][j] = false;
}
}
}

return dp[n][m];

}
public static void main(String args[]){
		String str1 = “abc”;
String str2 = “a?*”;


System.out.println(wildCard(str1,str2));
}
}

