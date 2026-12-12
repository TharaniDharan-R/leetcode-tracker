// Last updated: 12/12/2026, 2:54:15 PM
1class Solution {
2    public boolean checkString(String s) {
3        char c[]=s.toCharArray();
4        int a=0;
5        for(int i=0;i<c.length;i++){
6            if(c[i]=='a'){
7                a++;
8            }
9        }
10        for(int i=0;i<c.length;i++){
11            if(a>0 && c[i]=='b'){
12                return false;
13            }
14            a--;
15        }
16        return true;
17    }
18}