package Array_2D;

import java.util.ArrayList;
import java.util.List;

public class pascal_Triangle {
    static void main() {
            pascal_Triangle obj = new pascal_Triangle();

            List<List<Integer>> result = obj.generate(5);

            // Printing Pascal Triangle
            for (List<Integer> row : result) {
                for (Integer val : row) {
                    System.out.print(val + " ");
                }
                System.out.println();
            }
        }

        public List<List<Integer>> generate ( int n){

            List<List<Integer>> ans = new ArrayList<>();

            for (int i = 0; i < n; i++) {

                ans.add(new ArrayList<>());

                for (int j = 0; j <= i; j++) {

                    if (j == 0 || j == i) {
                        ans.get(i).add(1);
                    } else {

                        int val = ans.get(i - 1).get(j)
                                + ans.get(i - 1).get(j - 1);

                        ans.get(i).add(val);
                    }
                }
            }

            return ans;
        }

}