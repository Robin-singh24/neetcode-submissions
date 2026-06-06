class Solution {
    public String foreignDictionary(String[] words) {
        int n = words.length;
        List<Integer>[] adj = new ArrayList[26];
        int[] indegree = new int[26];
        boolean[] exists = new boolean[26];

        for(int i=0;i<26;i++){
            adj[i] = new ArrayList<>();
        }
        for(String word : words){
            for(char ch : word.toCharArray()){
                exists[ch-'a'] = true;
            }
        }

        for(int i=0;i<n-1;i++){
            String s1 = words[i];
            String s2 = words[i+1];

            if (s1.length() > s2.length() && s1.startsWith(s2)) {
                return "";
            }
            int len = Math.min(s1.length(),s2.length());
            for(int j=0;j<len;j++){
                if(s1.charAt(j)!=s2.charAt(j)){
                    char u = s1.charAt(j);
                    char v = s2.charAt(j);

                    if(u!=v){
                        int from = u-'a';
                        int to = v-'a';

                        if(!adj[from].contains(to)){
                            adj[from].add(to);
                            indegree[to]++;
                        }
                        break;
                    }
                }
            }
        }

        Queue<Integer> q = new LinkedList<>();
        int totalChar = 0;

        for(int i=0;i<26;i++){
            if(exists[i]){
                totalChar++;
                if(indegree[i]==0){
                    q.offer(i);
                }
            }
        }

        StringBuilder ans = new StringBuilder();

        while(!q.isEmpty()){
            int node = q.poll();
            ans.append((char)(node+'a'));
            for(int neigh : adj[node]){
                indegree[neigh]--;
                if(indegree[neigh]==0){
                    q.offer(neigh);
                }
            }
        }
        if(ans.length()!=totalChar){
            return "";
        }
        return ans.toString();
    }
}
