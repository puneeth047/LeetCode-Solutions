class Solution {
    public boolean judgeCircle(String moves) {
        int cntu=0;
        int cntl=0;
        int cntr=0;
        int cntd=0;
        if(moves.length()==1) return false;

        for(int i =0 ;i < moves.length() ; i++){
            
            if( moves.charAt(i) == 'U'){
                cntu++;
            }else if( moves.charAt(i) == 'L'){
                cntl++;
            }else if( moves.charAt(i) == 'R'){
                cntr++;
            }else{
                cntd++;
            }
        }

        if(cntl==cntr && cntu==cntd) return true;

        return false;

    }
}