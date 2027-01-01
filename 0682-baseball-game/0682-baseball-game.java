class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        int n = operations.length;
        
        

        for( int i = 0; i < n ; i++){

            if(operations[i].equals("C")){
                st.pop();
            }
            else if(operations[i].equals("D")){
                int a = st.pop();
                st.push(a);
                st.push(a*2);
            }
            else if(operations[i].equals("+")){
                int val2 = st.pop();
                int val1 = st.pop();
                st.push(val1);
                st.push(val2);
                st.push(val1+val2);
            }
            else{
                st.push(Integer.parseInt(operations[i]));
            }

        }

        int sum = 0;
        
        // while(!st.isEmpty()){
        //     sum+=st.pop();
        // }
        for (int x : st) sum += x;

        return sum;

    }
}