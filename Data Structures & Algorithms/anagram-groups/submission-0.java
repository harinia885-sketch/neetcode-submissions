class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> as=new ArrayList<>();
        boolean[] visited=new boolean[strs.length];
        for(int i=0;i<strs.length;i++){
            if(visited[i]){
                continue;
            }
            char[] ch=strs[i].toCharArray();
            Arrays.sort(ch);
            String s=new String(ch);
            List<String> l=new ArrayList<>();
            visited[i]=true;
            l.add(strs[i]);
            for(int j=i+1;j<strs.length;j++){
                if(visited[j]){
                    continue;
                }
                
                char[] chi=strs[j].toCharArray();
                Arrays.sort(chi);
                String r=new String(chi);
                if(r.equals(s)){
                    visited[j]=true;
                    l.add(strs[j]);
                }
            }
            as.add(l);
            
        }
        return as;
        
    }
}
