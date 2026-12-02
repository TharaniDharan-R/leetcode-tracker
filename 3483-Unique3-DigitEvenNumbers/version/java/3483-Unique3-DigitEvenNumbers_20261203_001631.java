// Last updated: 12/3/2026, 12:16:31 AM
1class Solution {
2    public int totalNumbers(int[] digits) {
3        HashSet<Integer> hs = new HashSet<>();
4        int n=digits.length;
5        for(int i=0;i<n;i++){
6            if(digits[i]!=0){
7            for(int j=0;j<n;j++){
8                if(i==j){
9                    continue;
10                }
11                for(int k=0;k<n;k++){
12                    if(k==i||k==j){
13                        continue;
14                    }
15                    if(digits[k]%2==0){
16                        int num=digits[i]*100+digits[j]*10+digits[k];
17                        hs.add(num);
18                    }
19                }
20            }
21        }
22        }
23        return hs.size();
24
25
26               
27    }
28    }
29