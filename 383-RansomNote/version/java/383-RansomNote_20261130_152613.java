// Last updated: 11/30/2026, 3:26:13 PM
1class Solution {
2    public boolean canConstruct(String a, String b) {
3        HashMap<Character,Integer> hm= new HashMap<>();
4        for(char c:b.toCharArray()){
5            hm.put(c,hm.getOrDefault(c,0)+1);
6        }
7        for(int i=0;i<a.length();i++){
8           char c= a.charAt(i);
9           int count=hm.getOrDefault(c,0);
10           if(count==0){
11            return false;
12           }
13           hm.put(c,count-1);
14        }
15        return true;
16    }
17}