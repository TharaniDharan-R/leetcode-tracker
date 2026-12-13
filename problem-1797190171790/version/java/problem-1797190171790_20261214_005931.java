// Last updated: 12/14/2026, 12:59:31 AM
1class Solution {
2    public String shiftingLetters(String s, int[] shifts) {
3       // StringBuilder sb= new StringBuilder(s);
4       int n=shifts.length;
5       long suf[]=new long[shifts.length];
6       suf[n-1]=shifts[n-1];
7       for(int i=n-2;i>=0;i--){
8        suf[i]+=shifts[i]+suf[i+1];
9        System.out.println(suf[i]);
10       }
11       char c[]=s.toCharArray();
12        for(int i=0;i<shifts.length;i++){
13           // for(int j=0;j<=i;j++){
14               
15                long v=(c[i]-'a');
16                // v=
17                v=(v+suf[i])%26;
18         //   System.out.println(v);
19                c[i]=(char)('a'+v);
20            //}
21        }
22        String ans="";
23        for( char a:c){
24            ans+=a;
25        }
26        return ans;
27    }
28}