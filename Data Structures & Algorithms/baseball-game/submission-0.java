class Solution {
    public int calPoints(String[] op) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<op.length;i++)
        {
            if(op[i].equals("D"))
            {
                st.push(2*st.peek());
            }
            else if(op[i].equals("+"))
            {
                int elm=st.pop();
                int nxt=elm+st.peek();
                st.push(elm);
                st.push(nxt);
            }
            else if(op[i].equals("C"))
            {

                st.pop();
            }
            else
            {
                
                st.push(Integer.parseInt(op[i]));
            
            }
        }
        int s=0;
        while(!st.isEmpty())
        {
            s+=st.pop();
        }
        return s;
    }
}