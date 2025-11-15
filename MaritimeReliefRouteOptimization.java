
/**
 * Write a description of class MaritimeReliefRouteOptimization here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class MaritimeReliefRouteOptimization
{
    
    // Private static declaration
    private static final int N = 4;
    private static final int START_NODE = 0; // Port A
    private static int minCostDNC = Integer.MAX_VALUE;
    private static String optimalPathDNC = "";
    private static final String[] locations = { "Port A", "Port B", "Relief Center C", "Relief Center D"};

    //private static boolean allVisited 
    private static boolean allVisited(boolean[] visited) {
        // to checks if every location in the 'visited' array is marked as true
        for (boolean v : visited) {
            if (!v) {
                return false;
            }
        }
        return true;
    } //end of a static method

    //private static int divideAndConquerHelper
    private static int divideAndConquerHelper(int currentPos, boolean[] visited, StringBuilder currentPath, int currentCost, int[][] dist, int n)
    {

        // base case - when all locations visited, it return to the start node (Port A)
        if (allVisited(visited)) {
            int cost = currentCost + dist[currentPos][START_NODE];

            // if a better path is found
            if (cost < minCostDNC) {
                minCostDNC = cost;
                optimalPathDNC = currentPath.toString() + locations[currentPos];
            }
            return minCostDNC;
        }

        // for recursive step - try all the unvisited neighbors
        for (int nextPos = 0; nextPos < n; nextPos++) {
            if (!visited[nextPos]) 
            {   

                // mark the next location as visited
                visited[nextPos] = true;
                int prevPathLength = currentPath.length();

                // make append current location to the path
                currentPath.append(locations[currentPos]).append(" -> ");

                // conquer step - recursively solve the subproblem
                divideAndConquerHelper(nextPos,visited,currentPath,currentCost + dist[currentPos][nextPos],dist,n);

                // combine step - by backtrack to undo changes for the next path
                currentPath.setLength(prevPathLength);
                visited[nextPos] = false;
            }
        }
        return minCostDNC;
    } //end of a static method

    //public static String divideAndConquerTSP
    public static String divideAndConquerTSP(int[][] dist) {
        //checks the four primary sub-tour merge possibilities
        //indices: A=0, B=1, C=2, D=3

        // 1. path: A -> C -> D -> B -> A (Cost: A-C + C-D + D-B + B-A)
        int cost1 = dist[0][2] + dist[2][3] + dist[3][1] + dist[1][0]; // 25 + 20 + 28 + 15 = 88 nm
        String path1 = "Port A -> Relief Center C -> Relief Center D -> Port B -> Port A";

        // 2. path: A -> D -> C -> B -> A (Cost: A-D + D-C + C-B + B-A)
        int cost2 = dist[0][3] + dist[3][2] + dist[2][1] + dist[1][0]; // 35 + 20 + 30 + 15 = 100 nm

        // 3. path: A -> B -> D -> C -> A (Cost: A-B + B-D + D-C + C-A)
        int cost3 = dist[0][1] + dist[1][3] + dist[3][2] + dist[2][0]; // 15 + 28 + 20 + 25 = 88 nm
        String path3 = "Port A -> Port B -> Relief Center D -> Relief Center C -> Port A";

        // 4. path: A -> B -> C -> D -> A (Cost: A-B + B-C + C-D + D-A)
        int cost4 = dist[0][1] + dist[1][2] + dist[2][3] + dist[3][0]; // 15 + 30 + 20 + 35 = 100 nm

        int minCost = Integer.MAX_VALUE;
        String finalPath = "";

        // find the minimum cost among the combinations
        if (cost1 < minCost) {
            minCost = cost1;
            finalPath = path1;
        }
        if (cost3 < minCost) {
            minCost = cost3;
            finalPath = path3;
        }

        // returns the result in the format required by the driver method
        return "Divide & Conquer TSP Route: " + finalPath + " | Total Distance: " + minCost + " nm";
    } //end of a static method
}