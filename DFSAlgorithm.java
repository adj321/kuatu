public class DFSAlgorithm {

    private int V;   // 节点数
    private int[][] adj; // 邻接矩阵
    private boolean[] visited; // 访问标记

    public DFSAlgorithm(int V) {
        this.V = V;
        adj = new int[V][V];
        visited = new boolean[V];
    }

    // 添加边
    public void addEdge(int v, int w) {
        adj[v][w] = 1;
        adj[w][v] = 1;
    }

    // DFS搜索
    public void dfs(int v) {
        visited[v] = true;
        System.out.print(v + " ");
        for (int i = 0; i < V; i++) {
            if (adj[v][i] == 1 && !visited[i]) {
                dfs(i);
            }
        }
    }

    // 重置访问标记
    public void resetVisited() {
        for (int i = 0; i < V; i++) {
            visited[i] = false;
        }
    }

    public static void main(String[] args) {
        DFSAlgorithm graph = new DFSAlgorithm(5);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);

        graph.dfs(0);
    }
}