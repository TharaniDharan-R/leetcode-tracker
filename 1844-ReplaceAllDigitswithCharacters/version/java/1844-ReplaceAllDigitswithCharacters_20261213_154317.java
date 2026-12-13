// Last updated: 12/13/2026, 3:43:17 PM
1class Solution {
2    public String replaceDigits(String s) {
3      String ans ="";
4      for(int i=0;i<s.length();i++){
5        if(!Character.isDigit(s.charAt(i))){
6            ans+=s.charAt(i);
7        }
8        else{
9          //  int c=s.charAt(i);
10        ans += (char)(s.charAt(i-1) + (s.charAt(i) - '0')); 
11       // ans+=(char)('a'+1);   
12           }
13      }
14      return ans;  
15    }
16}