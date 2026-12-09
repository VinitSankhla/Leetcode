class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] reachable = new boolean[128][128];
        for(int i = 0; i < 128; i++){
            reachable[i][i] = true;
        }
        for(int i = 0; i < mappings.length; i++){
            char from = mappings[i][0];
            char to = mappings[i][1];
            reachable[from][to] = true;
        }
        for(int i = 0; i <= s.length() - sub.length(); i++){
            boolean match = true;
            for(int j = 0; j < sub.length(); j++){
                int from = sub.charAt(j);
                int to = s.charAt(i + j);
                if(!reachable[from][to]){
                    match = false;
                    break;
                }
            }
            if(match) return true;
        }
        return false;
    }
}