class Solution {
    public List<List<Integer>> combine(int n, int k) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        backtracking(1, k, n, current, result);

        return result;
    }

    public void backtracking(int start, int k, int n,
                             List<Integer> current,
                             List<List<Integer>> result) {

        if (current.size() == k) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i <= n; i++) {

            current.add(i);

            backtracking(i + 1, k, n, current, result);

            current.remove(current.size() - 1);
        }
    }
}