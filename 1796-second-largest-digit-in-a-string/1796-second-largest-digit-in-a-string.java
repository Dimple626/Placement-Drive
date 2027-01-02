class Solution {
    public int secondHighest(String s) {
        int maxdigit=-1;
        int secondmax=-1;

        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                int v=c-'0';
                if(v>maxdigit){
                   secondmax=maxdigit;
                   maxdigit=v;
                   
                }else if(v<maxdigit && secondmax<v){
                    secondmax=v;
                }
            }
        }
        return secondmax;

    }
}