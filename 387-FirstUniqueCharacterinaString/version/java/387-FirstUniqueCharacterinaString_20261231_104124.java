// Last updated: 31/12/2026, 10:41:24
1class Solution {
2    public int firstUniqChar(String s) {
3        int[] count = new int[26];
4
5        for (int i = 0; i < s.length(); i++) {
6            count[s.charAt(i) - 'a']++;
7        }
8
9        for (int i = 0; i < s.length(); i++) {
10            if (count[s.charAt(i) - 'a'] == 1) {
11                return i;
12            }
13        }
14
15        return -1;
16    }
17}