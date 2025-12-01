package muellabfuhr.algorithm.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class City {

    private Map<Integer, List<Path>> city = new HashMap<>();

    public void removeAllDeadEnd() {

        List<Integer> removed = new ArrayList<>();

        for (var node : city.keySet()) {
            var neighbours = city.get(node);

            if (neighbours.size() == 1) {
                city.remove(node);
                removed.add(node);
            }
        }

        for (var node : city.keySet()) {

            var neighbours = city.get(node);
            neighbours.removeIf(removed::contains);
        }
    }

    public List<Integer> getAllEvilNodes() {

        List<Integer> nodesWithUnequalNeighbours = new ArrayList<>();

        for (var node : city.keySet()) {

            var paths = city.get(node);
            var isPathSizeOdd = paths.size() % 2 != 0;

            if (isPathSizeOdd) {
                nodesWithUnequalNeighbours.add(node);
            }
        }

        return nodesWithUnequalNeighbours;
    }
}
