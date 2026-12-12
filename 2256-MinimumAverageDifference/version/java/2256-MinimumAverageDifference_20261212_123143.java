// Last updated: 12/12/2026, 12:31:43 PM
1class Solution {
2    public int minimumAverageDifference(int[] nums) {
3        int n=nums.length;
4        long minavg=Integer.MAX_VALUE;
5        int c=0;
6        // if(n==1)
7        // return 0;
8        //int c=0
9        long p[]=new long[n];
10        p[0]=nums[0];
11        for(int i=1;i<n;i++){
12            p[i]=p[i-1]+nums[i];
13        }
14        long s[]=new long[n];
15        s[n-1]=0;
16        for(int i=n-2;i>=0;i--){
17            s[i]=s[i+1]+nums[i+1];
18        }
19            long pavg=0;
20            long savg=0;
21        for(int i=0;i<n;i++){
22            long avg=0;
23           pavg=p[i]/(i+1);
24           if(i!=n-1)
25           savg=s[i]/(n-(i+1));
26           else
27           savg=0;
28           
29            avg =Math.abs(pavg-savg);
30            if(avg<minavg){
31            minavg=avg;
32            c=i;
33            }
34        }
35        System.out.print(minavg);
36        return c;
37    }
38}