import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class TravelMap {
    public HashMap<String, Map<String, Integer>> connections;

    public TravelMap() {
        this.connections = new HashMap<String, Map<String, Integer>>();
    }

    public void addConnection(String city_1, String city_2, int distance) {
        if (distance <= 0) {
            throw new IllegalArgumentException("Distance needs to be positive.");
        }

        connections.putIfAbsent(city_1, new HashMap<>());
        connections.putIfAbsent(city_2, new HashMap<>());

        connections.get(city_1).put(city_2, distance);
        connections.get(city_2).put(city_1, distance);
    }

    public List<String> getShortestPath(String start, String end) {
        if (!connections.containsKey(start) || !connections.containsKey(end)) {
            return new ArrayList<>();
        }

        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> previous = new HashMap<>();
        Set<String> visited = new HashSet<>();

        for (String city : connections.keySet()) {
            distances.put(city, Integer.MAX_VALUE);
        }
        distances.put(start, 0);

        while (visited.size() < connections.size()) {
            String current = null;
            for (String city : connections.keySet()) {
                if (!visited.contains(city) && (current == null || distances.get(city) < distances.get(current))) {
                    current = city;
                }
            }

            if (distances.get(current) == Integer.MAX_VALUE) {
                break;
            }

            visited.add(current);

            for (Map.Entry<String, Integer> neighbor : connections.get(current).entrySet()) {
                String next = neighbor.getKey();
                int newDistance = distances.get(current) + neighbor.getValue();

                if (newDistance < distances.get(next)) {
                    distances.put(next, newDistance);
                    previous.put(next, current);
                }
            }
        }

        if (distances.get(end) == Integer.MAX_VALUE) {
            return new ArrayList<>();
        }

        List<String> path = new ArrayList<>();
        for (String city = end; city != null; city = previous.get(city)) {
            path.add(city);
        }
        Collections.reverse(path);
        return path;
    }

    public int getShortestDistance(String start, String end) {
        List<String> path = getShortestPath(start, end);

        if (path.isEmpty()) {
            return -1;
        }

        int total = 0;
        for (int i = 0; i < path.size() - 1; i++) {
            String from = path.get(i);
            String to = path.get(i + 1);

            total += connections.get(from).get(to);
        }

        return total;
    }
}
