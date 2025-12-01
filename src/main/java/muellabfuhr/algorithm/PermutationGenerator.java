package muellabfuhr.algorithm;

import java.util.ArrayList;
import java.util.List;

public class PermutationGenerator {

    List<List<Integer>> all = new ArrayList<>();

    public List<List<Integer>> getPermutations(List<Integer> nodes) {

        getPermutations(nodes, new ArrayList<>(), 0);
        return all;
    }

    public void getPermutations(List<Integer> nodes, List<Integer> current, int lastAvailable) {

        if (current.size() >= nodes.size()) {
            System.out.println(current);
            all.add(current);
            return;
        }

        if (lastAvailable >= nodes.size()) {
            System.out.println(current);
            all.add(current);
            return;
        }

        for (int i = 0; i < nodes.size(); i++) {
            int curr = nodes.get(i);

            if (!current.contains(curr)) {
                current.add(curr);
                getPermutations(nodes, current, lastAvailable + 1);
                current.removeLast();
            }
        }
    }
}
