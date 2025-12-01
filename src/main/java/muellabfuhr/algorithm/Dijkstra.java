package muellabfuhr.algorithm;

import muellabfuhr.algorithm.model.Path;
import org.w3c.dom.Node;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Dijkstra {

    private record Node(int cost, int name, Node prev) {}

    public void getShortestPath(Map<Integer, Path> city, Path start, Path end) {

        PriorityQueue<Node> nextNodes = new PriorityQueue<>();
        List<Integer> visited = new ArrayList<>();

        nextNodes.add(start);

        for
    }
}
