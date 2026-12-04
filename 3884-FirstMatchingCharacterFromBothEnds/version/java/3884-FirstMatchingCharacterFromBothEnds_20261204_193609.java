// Last updated: 12/4/2026, 7:36:09 PM
1class Solution {
2    public int firstMatchingIndex(String s) {
3        char c[]=s.toCharArray();
4        for(int i=0;i<c.length;i++){
5            if(c[i]==c[c.length-i-1])
6            return i;
7        }
8        return -1;
9    }
10}