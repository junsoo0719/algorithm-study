import java.util.*;

class Solution {
    public int solution(int n, int[][] costs) {
        // 섬이 1개라면 다리 필요 X
        if (n == 1) {
            return 0;
        }

        /*
        크루스칼 알고리즘:
        1. 모든 다리를 건설 비용이 작은 순서로 정렬
        2. 두 섬이 서로 다른 그룹에 속할 때만 다리 선택
        3. 선택한 다리로 두 그룹 합침
        4. 다리를 n - 1개 선택하면 모든 섬이 연결됨

        같은 그룹의 섬들은 이미 다른 다리들을 통해 이동 가능
        그 사이에 다리를 추가하면 사이클이 생기므로 선택 X
         */

        // 입력 배열 순서 유지를 위해 바깥 배열 복사
        int[][] sortedCosts = costs.clone();

        // 건설 비용 작은 다리부터 확인
        Arrays.sort(
                sortedCosts,
                Comparator.comparingInt((int[] edge) -> edge[2])
        );

        /*
        Union-Find: 섬들이 어떤 연결 그룹에 속하는지 관리

        parent[i]: 그룹 대표를 찾기 위해 따라갈 부모 번호
                    parent[i] == i이면 i가 해당 그룹의 대표
        size[root]: root가 대표인 그룹에 포함된 섬 개수

        parent 관계는 그룹 관리용이며 실제 다리의 연결 모양과는 다름
         */

        int[] parent = new int[n];
        int[] size = new int[n];

        // 처음에는 각 섬이 별도의 그룹
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        // 선택한 다리들의 총 비용
        int answer = 0;
        // 선택한 다리 개수
        int selected = 0;

        for (int[] edge : sortedCosts) {
            // 다리 양 끝에 있는 두 섬의 대표를 찾음
            int rootA = find(parent, edge[0]);
            int rootB = find(parent, edge[1]);

            // 대표가 같다면 이미 서로 이동 가능한 두 섬
            // 이 다리를 추가해도 새 그룹이 연결되지 않고 사이클만 생김
            if (rootA == rootB) {
                continue;
            }

            /*
            서로 다른 그룹이므로 이 다리를 선택하고 그룹을 합침

            작은 그룹을 큰 그룹 아래에 연결하면
            부모 관계가 길어지는 것을 줄여 find()를 빠르게 가능
            그룹 크기가 같을 때는 어느 쪽에 붙여도 상관 X
             */

            if (size[rootA] < size[rootB]) {
                parent[rootA] = rootB;
                size[rootB] += size[rootA];
            } else {
                parent[rootB] = rootA;
                size[rootA] += size[rootB];
            }

            answer += edge[2];
            selected++;

            /*
            처음 그룹은 n개이고, 다리를 선택할 때마다 하나씩 줄어듦
            사이클 없이 n - 1개의 다리를 선택하면 그룹이 하나가 되므로
            모든 섬이 연결되며 더 이상 다리를 확인할 필요 X
             */

            if (selected == n - 1) {
                break;
            }
        }

        return answer;
    }

    private int find(int[] parent, int node) {
        // 자기 자신이 부모라면 그룹의 대표이므로 그대로 반환
        if (parent[node] == node) {
            return node;
        }

        /*
        부모를 따라가 최종 대표를 찾고, 그 대표를 바로 부모로 저장
        이를 경로 압축이라고 함

        예: 3 -> 1-> 0이엇다면 find(3) 호출 후 3 -> 0이 됨
        다음에 대표를 찾을 때 중간 노드를 거치지 않아도 됨
         */

        parent[node] = find(parent, parent[node]);

        return parent[node];
    }
}