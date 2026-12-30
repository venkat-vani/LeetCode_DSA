class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        backtracking(0, candidates, target, current, result);

        return result;
    }

    public void backtracking(int index, int[] candidates,
                             int target, List<Integer> current,
                             List<List<Integer>> result) {

        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        if (index == candidates.length || target < 0) {
            return;
        }

        // Choose
        current.add(candidates[index]);

        // Explore: reuse the same element
        backtracking(index, candidates, target - candidates[index],
                     current, result);

        // Undo
        current.remove(current.size() - 1);

        // Skip the current element
        backtracking(index + 1, candidates, target,
                     current, result);
    }
}