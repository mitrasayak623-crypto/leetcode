class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] visited = new boolean[rooms.size()];
        Stack<Integer> st = new Stack<>();

        st.push(0);
        visited[0] = true;

        int count = 1;

        while (!st.isEmpty()) {
            int room = st.pop();

            for (int key : rooms.get(room)) {
                if (!visited[key]) {
                    visited[key] = true;
                    count++;
                    st.push(key);
                }
            }
        }

        return count == rooms.size();
    }
}