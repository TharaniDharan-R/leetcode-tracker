// Last updated: 12/21/2026, 10:24:08 AM
1class Solution {
2    public boolean isPrefixString(String s, String[] words) {
3        StringBuilder sb= new StringBuilder();
4        for(int i=0;i<words.length;i++){
5            sb.append(words[i]);
6            if(sb.toString().equals(s)){
7                return true;
8            }
9            if(sb.length()>s.length()){
10                return false;
11            }
12        }
13        return false;
14    }
15}