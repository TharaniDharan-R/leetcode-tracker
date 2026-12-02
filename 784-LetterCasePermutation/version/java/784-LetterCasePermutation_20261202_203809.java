// Last updated: 12/2/2026, 8:38:09 PM
1class Solution {
2    public static void rec(char arr[],List<String> l,int idx)
3    {
4        l.add(new String(arr));
5
6        for(int i=idx;i<arr.length;i++)
7        {
8            if(Character.isLetter(arr[i]))
9            {
10                char temp=arr[i];
11                if(Character.isUpperCase(arr[i]))
12                {
13                    arr[i]=Character.toLowerCase(arr[i]);
14                }
15                else
16                {
17                    arr[i]=Character.toUpperCase(arr[i]);
18                }
19
20                rec(arr,l,i+1);
21                arr[i]=temp;
22            }
23        }
24    }
25    public List<String> letterCasePermutation(String s) {
26        List<String> l=new ArrayList<>();
27        rec(s.toCharArray(),l,0);
28        return l;
29    }
30}