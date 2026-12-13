class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        String sb = new String();
    
        for(String s : word1){
            sb = sb + s;
        }
        
        String sb1 = new String();
        
        for(String s1 : word2){
            sb1 = sb1 + s1;
        }
        return sb.equals(sb1);
    }
}