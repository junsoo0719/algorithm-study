import java.util.*;

class Solution {
    public int solution(int n, int[][] wires) {
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        // 전선은 양방향이므로 양쪽에 연결 정보 저장
        for (int[] wire : wires) {
            graph.get(wire[0]).add(wire[1]);
            graph.get(wire[1]).add(wire[0]);
        }

        /*
        subtreeSize[v]:
        1번 송전탑을 루트로 정했을 때, v 자신과 그 아래에 있는 모든 송전탑 개수
         */
        int[] subtreeSize = new int[n + 1];
        dfs(1, 0, graph, subtreeSize);

        int answer = n;

        /*
        루트가 아닌 모든 송전탑에는 부모와 연결된 전선이 하나씩 존재
        그 전선을 끊으면 해당 송전탑의 서브트리가 별도 전력망이 됨

        1번은 루트이므로 제외
         */
        for (int node = 2; node <= n; node++) {
            int first = subtreeSize[node];
            int second = n - first;

            answer = Math.min(answer, Math.abs(first - second));
        }
        
        return answer;
    }

    private int dfs(int cur, int parent, List<List<Integer>> graph, int[] subtreeSize) {
        // 현재 송전탑 자신을 먼저 포함
        int count = 1;

        for (int next : graph.get(cur)) {
            /*
            양방향 그래프이므로 부모로 돌아가는 연결도 존재
            부모를 제외하고 자식 방향으로만 탐색

            트리는 사이클이 없으므로 별도의 visited 배열 없이
            부모만 제외해도 중복 방문 방지 가능
             */
            if (next == parent) {
                continue;
            }

            // 자식의 서브트리 크기를 구해서 현재 크기에 더함
            count += dfs(next, cur, graph, subtreeSize);
        }

        // 현재 송전탑을 루트로 하는 서브트리 크기 저장
        subtreeSize[cur] = count;

        // 부모가 자신의 서브트리 크기를 계산할 수 있도록 반환
        return count;
    }
}