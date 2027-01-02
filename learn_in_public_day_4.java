public class DP{

	public static int mountainRanges(int n){

int dp[] = new int[n+1];

dp[0] = 1;
if(n >=1){
dp[1] = 1;
}

for(int i = 2;i<=n;i++){
	for(int j = 0;j<i;j++){
	int inside = dp[j];
	int outside = dp[i-j-1];
	dp[i] += inside*outside;
}
}


}
return dp[n];

}
	public static int countTrees(int n){
	//creating table;
	int dp[] = new int[n+1];
	
	//base cases..
	dp[0] = dp[1] = 1;
	
	for(int i = 2;i<=n;i++){
		int ans = 0;
	for(int j = 0;j<i;j++){
	int left_sub = dp[j];
	int right_sub = dp[i-j-1];
	dp[i]+=left_sub*right_sub;

}
}
return dp[n]
}
	public static void main(String args[]){
int n = 4;
	System.out.println(countTrees(n));
}
}

import java.util.*;
public class DP{

	public static int mcm(int arr[],int i,int j){
	//base case
	if (i==j){
	return 0;
}
int ans = Integer.MAX_VALUE;

for(int k = i;k<=j-1;k++){

int cost1 = mcm(arr,i,k);
int cost2 = mcm(arr,k+1,j);
int cost3 = arr[i-1]*arr[k]*arr[j];
int finalCost = cost1+cost2+cost3;
ans = Math.min(finalCost,ans);
	
}
return ans;
}
	public static void main(String args[]){
	int arr[] = {1,2,3,4};
	int n = arr.length;
	System.out.println(mcm(arr,1,n-1));
}
}
