class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
 // Step 1: Create adjacency list
        List<List<int[]>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        // Step 2: Convert edge list into adjacency list
        for (int[] flight : flights) {
            int u = flight[0];
            int v = flight[1];
            int price = flight[2];

            graph.get(u).add(new int[]{v, price});
        }
        int[]dist = new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[src]=0;

        // Step 3:  Queue
        // {cost, node, flightsUsed}
        Queue<int[]>pq= new LinkedList<>();

        pq.offer(new int[]{0, src, 0});

        // Step 4: Process routes
        while (!pq.isEmpty()) {

            int[] current = pq.poll();

            int cost = current[0];
            int node = current[1];
            int flightsUsed = current[2];

            // Cheapest valid route to destination

            if (flightsUsed>k) {
                continue;
            }

            // Visit all outgoing flights
            for (int[] edge : graph.get(node)) {

                int nextNode = edge[0];
                int price = edge[1];

                int newCost = cost + price;
if(newCost<dist[nextNode]){
    dist[nextNode]=newCost;
                pq.offer(new int[]{
                    newCost,
                    nextNode,
                    flightsUsed + 1
                });
}
            }
        }

        return dist[dst]==Integer.MAX_VALUE?-1:dist[dst];
    }
}
