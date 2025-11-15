import java.util.*;

 
public class MaritimeReliefRouteOptimization { 
 
    // Distance Matrix (Adjacency Matrix) 
    static int[][] distanceMatrix = { 
        {0, 15, 25, 35},   
        {15, 0, 30, 28},   
        {25, 30, 0, 20},   
        {35, 28, 20, 0}    
    }; 
 
    // Location names 
    static String[] locations = {"Port A", "Port B", "Relief Center C", "Relief Center D"};
    
    // Greedy TSP Implementation for Relief Route Optimization Problem (RROP)

    public static String greedyTSP(int[][] dist) {
        int n = dist.length;                     // Number of locations
        boolean[] visited = new boolean[n];      // To mark visited locations
        int totalDistance = 0;                   // Total distance traveled
        int current = 0;                         // Start from Port A (index 0)
        visited[current] = true;                 // Mark Port A as visited
        StringBuilder route = new StringBuilder();
        route.append(locations[current]);        // Start route
    
        // Repeat until all locations are visited
        for (int step = 1; step < n; step++) {
            int nextCity = -1;
            int minDist = Integer.MAX_VALUE;
    
            // Find the nearest unvisited location
            for (int j = 0; j < n; j++) {
                if (!visited[j] && dist[current][j] < minDist) {
                    minDist = dist[current][j];
                    nextCity = j;
                }
            }
    
            // Move to the nearest location
            visited[nextCity] = true;
            totalDistance += minDist;
            route.append(" -> ").append(locations[nextCity]);
            current = nextCity;
        }
    
        // Return to the starting point (Port A)
        totalDistance += dist[current][0];
        route.append(" -> ").append(locations[0]);
    
        // Final output
        return "Greedy TSP Route: " + route.toString() + " | Total Distance: " + totalDistance + " nm";
    }
    
    // Driver method 
    public static void main(String[] args)  
   { 
        System.out.println(greedyTSP(distanceMatrix)); 
    } 
}

