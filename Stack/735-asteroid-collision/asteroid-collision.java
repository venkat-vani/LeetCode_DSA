
class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < asteroids.length; i++) {

            while (!st.isEmpty() && st.peek() > 0 &&
                   asteroids[i] < 0 &&
                   st.peek() < -asteroids[i]) {

                st.pop();
            }

            if (!st.isEmpty() && st.peek() > 0 &&
                asteroids[i] < 0 &&
                st.peek() == -asteroids[i]) {

                st.pop();
                continue;
            }

            if (!st.isEmpty() && st.peek() > 0 &&
                asteroids[i] < 0) {

                continue;
            }

            st.push(asteroids[i]);
        }

        int[] ans = new int[st.size()];

        for (int i = 0; i < st.size(); i++) {
            ans[i] = st.get(i);
        }

        return ans;
    }
}
