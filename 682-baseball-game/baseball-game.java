import java.util.Stack;
class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        for(String op : operations){
            if(op.equals("+")){
                int t = st.pop();
                int n = t + st.peek();
                st.push(t);
                st.push(n);
            }
            else if(op.equals("D")){
                st.push(2 * st.peek());
            }
            else if(op.equals("C")){
                st.pop();
            }
            else{
                st.push(Integer.parseInt(op));
            }
        }
            int ts = 0;
            for(int score : st){
                ts += score;}
            return ts;
     }
}