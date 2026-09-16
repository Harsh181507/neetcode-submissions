class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> graph = new HashMap<>();
        for(int i=0; i<tickets.size(); i++){
            String from = tickets.get(i).get(0);
            String to = tickets.get(i).get(1);

            if(!graph.containsKey(from)){
                graph.put(from, new PriorityQueue<>());
            }
            graph.get(from).offer(to);
        }
        List<String> result = new ArrayList<>();
        dfs("JFK", result, graph);
        Collections.reverse(result);
        return result;
    }
    public void dfs(String airport, List<String> result, Map<String, PriorityQueue<String>> graph){
        if(graph.containsKey(airport)){
            PriorityQueue<String> dest = graph.get(airport);
            while(!dest.isEmpty()){
                String next = dest.poll();
                dfs(next,result, graph);
            }
        }
        result.add(airport);
    }
}
