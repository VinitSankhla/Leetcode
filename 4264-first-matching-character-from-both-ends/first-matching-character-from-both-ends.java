class Solution {
    public int firstMatchingIndex(String s) {
        char[] a = s.toCharArray();
        for(int i = 0; i < a.length; i++){
            if(a[i] == a[a.length - i - 1]) return i;
            else continue;
        }
        return -1;
    }
}