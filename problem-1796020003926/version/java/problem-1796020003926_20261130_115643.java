// Last updated: 11/30/2026, 11:56:43 AM
1class Solution {
2    public boolean canAliceWin(int n) {
3        int alice=10;
4        int bob=alice--;
5        int a=0;
6        int b=0;
7       while(n!=0 || n>0){
8        if(n>alice){
9        n=n-alice;
10        a++;
11        }
12        else
13        break;
14        alice-=2;
15        if(n>=bob){
16        n=n-bob;
17        b++;
18        }
19        else
20        break;
21        bob-=2;
22       }
23       if(a>b)
24       return true;
25       return false;
26    }
27}