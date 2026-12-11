class Solution {

    ArrayList<Boolean> visited = new ArrayList<>();
    ArrayList<Boolean> pathVisited = new ArrayList<>();

    int[] arr;
    int index = 0;

    private boolean DFS(int node, ArrayList<ArrayList<Integer>> adj) {

        visited.set(node, true);
        pathVisited.set(node, true);

        for(int n : adj.get(node)) {
            if(pathVisited.get(n))
                return false;

            if(!visited.get(n)) {
                if(!DFS(n, adj))
                    return false;
            }
        }

        pathVisited.set(node, false);

        arr[index] = node;
        index++;

        return true;
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        visited = new ArrayList<>();
        pathVisited = new ArrayList<>();

        arr = new int[numCourses];
        index = 0;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
            visited.add(false);
            pathVisited.add(false);
        }

        for(int i = 0; i < prerequisites.length; i++) {
            int course = prerequisites[i][0];
            int prerequisite = prerequisites[i][1];

            adj.get(prerequisite).add(course);
        }

        for(int i = 0; i < numCourses; i++) {
            if(!visited.get(i)) {
                if(!DFS(i, adj))
                    return new int[0];
            }
        }

        for(int i = 0; i < numCourses / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[numCourses - 1 - i];
            arr[numCourses - 1 - i] = temp;
        }

        return arr;
    }
}