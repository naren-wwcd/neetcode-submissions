class Solution {
    public int evalRPN(String[] t) {
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < t.length; i++) {
            if (t[i].equals("+")) {
                int f = st.pop();
                int s = st.pop();
                st.push(f + s);
            }
            else if(t[i].equals("-"))
            {
                int f = st.pop();
                int s = st.pop();
                st.push(s - f);
            }
            else if(t[i].equals("*"))
            {
                int f = st.pop();
                int s = st.pop();
                st.push(s * f);
            }
            else if(t[i].equals("/"))
            {
                int f = st.pop();
                int s = st.pop();
                st.push(s / f);
            }
            else
            {
                st.push(Integer.parseInt(t[i]));
            }
        }
        return st.pop();
    }
}
