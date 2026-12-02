// Last updated: 12/2/2026, 10:12:42 PM
1class Solution {
2    public boolean mul(int n, long i){
3       
4        long sum=i*2;
5        if(sum>n){
6            return false;
7        }
8        if(sum==n){
9            return true;
10        }
11      return mul(n,sum);
12    }
13    public boolean isPowerOfTwo(int n) {
14         if(n==1 ){
15            return true;
16        }
17        if(n<=0){
18            return false;
19        }
20        return mul(n,1);
21    }
22}