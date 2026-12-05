class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for (char a : s.toCharArray()) {
            if (st.isEmpty()) {
                st.push(a);
            } else {
                char x = st.peek();
                int diff = Math.abs(a - x);
                if (diff == 1 || diff == 25) {
                    st.pop();
                } else {
                    st.push(a);
                }
            }
        }
        StringBuilder ans = new StringBuilder();
        while (!st.isEmpty()) {
            ans.append(st.pop());
        }
        return ans.reverse().toString();
    }
}