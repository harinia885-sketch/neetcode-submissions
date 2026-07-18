class Solution {
    public boolean isAnagram(String s, String t) {
        int n=s.length();
        int m=t.length();
        if(n!=m){
            return false;
        }
        char[] u=s.toCharArray();
        char[] v=t.toCharArray();
        Arrays.sort(u);
        Arrays.sort(v);
        for(int i=0;i<n;i++){
            if(u[i]!=v[i]){
                return false;
            }
        }
        return true;
    }
}
