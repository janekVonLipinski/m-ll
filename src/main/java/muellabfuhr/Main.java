package muellabfuhr;

import muellabfuhr.algorithm.PermutationGenerator;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        PermutationGenerator gen = new PermutationGenerator();
        List<Integer> ints = new ArrayList<>(List.of(1, 2, 3, 4));

        var res = gen.getPermutations(ints);
        System.out.println(res);
    }
}
