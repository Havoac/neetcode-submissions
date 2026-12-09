class Solution {
    ArrayList<Boolean> visited = new ArrayList<>();
    ArrayList<Boolean> pathVisited = new ArrayList<>();

    boolean DFS(int node, ArrayList<ArrayList<Integer>> adj) {
        visited.set(node, true);
        pathVisited.set(node, true);

        for(Integer neighbour:adj.get(node)) {
            int n = neighbour;

            if(pathVisited.get(n))
            return false;

            if(visited.get(n))
            continue;

            if(!DFS(n, adj))
            return false;
        }

        pathVisited.set(node, false);

        return true;
    }

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i=0 ; i<numCourses ; i++)
        {
            adj.add(new ArrayList<>());
            visited.add(false);
            pathVisited.add(false);
        }

        for(int i=0 ; i<prerequisites.length ; i++) {
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }

        for(int i=0 ; i<numCourses ; i++) {
            if(visited.get(i))
            continue;

            if(!DFS(i, adj))
            return false;
        }

        return true;
    }
}
