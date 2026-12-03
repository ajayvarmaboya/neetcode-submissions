class Solution {
    Boolean [][]t=new Boolean[21][21];
    boolean solve(int i,int j,String s,String p){
        if(p.length()==j){
            return s.length()==i;
        }
        if(t[i][j]!=null){
            return t[i][j];
        }
        boolean first_char_matched=false;

        if(i<s.length() && (p.charAt(j)==s.charAt(i)||p.charAt(j)=='.')){
            first_char_matched=true;
        }
        if(j + 1 < p.length() && p.charAt(j+1)=='*'){
            boolean not_take=solve(i,j+2,s,p);
            boolean take=first_char_matched && solve(i+1,j,s,p);

            return t[i][j]=not_take||take;
        }
        return t[i][j]=first_char_matched && solve(i+1,j+1,s,p);
    }
    public boolean isMatch(String s, String p) {
        return solve(0,0,s,p);
        
    }
}
