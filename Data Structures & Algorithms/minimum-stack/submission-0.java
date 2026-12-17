class MinStack {

    Stack<Node> st;

    public MinStack() {
        st=new Stack<>();
    }
    
    public void push(int val) {
        int min=0;
        if(!st.isEmpty())
        {
            min=Math.min(st.peek().min,val);
        }
        else
        {
            min=val;
        }
        
        st.push(new Node(val,min));
    }
    
    public void pop() {
        st.pop();
    }
    
    public int top() {
        if(st.isEmpty())
        {
            return -1;
        }
        return st.peek().elm;
    }
    
    public int getMin() {
        if(st.isEmpty())
        {
            return -1;
        }
        return st.peek().min;
    }
}

class Node
{
    int elm;
    int min;
    Node(int elm,int min)
    {
        this.elm=elm;
        this.min=min;
    }
}
