
class Tuple {
    TreeNode node;
    int row;
    int col;

    Tuple(TreeNode node, int row, int col) {
        this.node = node;
        this.row = row;
        this.col = col;
    }
}

class Solution {

    public List<List<Integer>> verticalTraversal(TreeNode root) {

        // Column -> Row -> PriorityQueue
        TreeMap<Integer,
            TreeMap<Integer, PriorityQueue<Integer>>> map = new TreeMap<>();

        // Queue for BFS
        Queue<Tuple> q = new LinkedList<>();

        // Root starts at row 0, column 0
        q.offer(new Tuple(root, 0, 0));

        while (!q.isEmpty()) {

            Tuple tuple = q.poll();

            TreeNode node = tuple.node;
            int x = tuple.row;
            int y = tuple.col;

            // Create column if it does not exist
            if (!map.containsKey(y)) {
                map.put(y, new TreeMap<>());
            }

            // Create row if it does not exist
            if (!map.get(y).containsKey(x)) {
                map.get(y).put(x, new PriorityQueue<>());
            }

            // Insert node value
            map.get(y).get(x).offer(node.val);

            // Move to left child
            if (node.left != null) {
                q.offer(new Tuple(node.left, x + 1, y - 1));
            }

            // Move to right child
            if (node.right != null) {
                q.offer(new Tuple(node.right, x + 1, y + 1));
            }
        }

        // Build final answer
        List<List<Integer>> result = new ArrayList<>();

        for (TreeMap<Integer, PriorityQueue<Integer>> rows : map.values()) {

            List<Integer> column = new ArrayList<>();

            for (PriorityQueue<Integer> nodes : rows.values()) {

                while (!nodes.isEmpty()) {
                    column.add(nodes.poll());
                }
            }

            result.add(column);
        }

        return result;
    }
}

