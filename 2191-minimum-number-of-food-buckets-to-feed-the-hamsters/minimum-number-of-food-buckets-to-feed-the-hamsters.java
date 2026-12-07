class Solution {
    public boolean fed(char[] str, int i){
        if(i-1>=0 && str[i-1] == 'B' || i+1<str.length && str[i+1] == 'B'){
            return true;
        }
        return false;
    }
    public int minimumBuckets(String hamsters) {
        char[] str = hamsters.toCharArray();
        int count = 0;
        for(int i = 0; i < str.length; i++){
            if(str[i] != 'H') continue;
            else{
                if(fed(str,i))continue;
                else{
                    if(i+1<str.length && str[i+1] == '.'){
                        str[i+1]='B';
                        count++;
                    }
                    else if(i-1>=0 && str[i-1] == '.'){
                        str[i-1]='B';
                        count++;
                    }
                    else return -1;
                }
            }
        }
        return count;
    }
}