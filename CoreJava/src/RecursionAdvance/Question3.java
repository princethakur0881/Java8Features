package RecursionAdvance;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Question3 {

    // Wrapper method to initialize lists and start recursion
    static List<List<Integer>> printAllSubsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        createSubset(nums, 0, res, subset);
        return res;
    }

    // Recursive helper method
    static void createSubset(int[] nums, int i, List<List<Integer>> res, List<Integer> subset) {
        // Base case: reached the end of the array
        if (i == nums.length) {
            res.add(new ArrayList<>(subset));
            return;
        }

        // Include the current element
        subset.add(nums[i]);
        createSubset(nums, i + 1, res, subset);

        // Exclude the current element (backtrack)
        subset.remove(subset.size() - 1);
        createSubset(nums, i + 1, res, subset);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }
        br.close();

        // Store and print the result
        List<List<Integer>> allSubsets = printAllSubsets(arr);
        System.out.println(allSubsets);
    }
}
