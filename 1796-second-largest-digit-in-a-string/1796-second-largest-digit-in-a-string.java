class Solution {
    public int secondHighest(String s) {
            int frist=-1, second=-1;
            for(char c:s.toCharArray()){
                if(c>='0' && c<='9'){
                    int d=c-'0';
                    if(d > frist){
                        second=frist;
                        frist=d;
                    }
                    else if (d<frist && d>second){
                        second=d;
                    }
                }
                
            }
             return second;
    }
}