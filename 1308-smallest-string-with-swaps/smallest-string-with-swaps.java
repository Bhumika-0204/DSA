class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        char[] res = new char[n];

        UnionFind uf = new UnionFind(n);
        for(List<Integer> edge: pairs) {
            int u = edge.get(0);
            int v = edge.get(1);
            uf.union(u, v); // union the edges
        }
        
        Map<Integer, List<Integer>> graph = new HashMap<>(); // build graph!
        for(int i = 0; i <n; i++) {
            int root = uf.find(i);
            graph.computeIfAbsent(root, _ -> new ArrayList<>()).add(i);
        }
    
        for(List<Integer> con: graph.values()) {
            List<Character> chars = new ArrayList<>();
            for(int idx: con) {
                chars.add(s.charAt(idx));
            }
            Collections.sort(chars);    // sort chars in the group
            for(int i=0; i <con.size(); i++) {
                res[con.get(i)] = chars.get(i);
            }
        }
        return new String(res);
    }
}

class UnionFind {
    private int[] parent;
    private int[] size;
    public UnionFind(int n) {
        parent = new int[n];
        size = new int[n]; // number of elements in each connected component. // not rank!
        for(int i=0; i<n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }
    public int find(int i) {
        if(parent[i] != i) parent[i] = find(parent[i]);
        return parent[i];
    }

    public void union(int a, int b) {
        int pa = find(a);
        int pb = find(b);
        if(pa == pb) return;
       
        if(size[pa] > size[pb]) {
            parent[pb] = pa;
            size[pa] += size[pb]; // merged component size increases!
        } 
        else if(size[pa] < size[pb]){
            parent[pa] = pb;
            size[pb] += size[pa];
        } 
        else{
             parent[pa] = pb;
            size[pb] += size[pa];
        }
        
    }
}