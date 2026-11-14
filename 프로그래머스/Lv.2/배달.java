import java.util.*;

class Solution {

    private static class Edge {
        final int to;
        final int time;

        Edge(int to, int time) {
            this.to = to;
            this.time = time;
        }
    }

    private static class State {
        final int village;
        final int distance;

        State(int village, int distance) {
            this.village = village;
            this.distance = distance;
        }
    }

    public int solution(int N, int[][] road, int K) {
        List<List<Edge>> graph = new ArrayList<>();

        for (int i = 0; i <= N; i++) {
            graph.add(new ArrayList<>());
        }

        // 양방향 도로이므로 양쪽 마을에 모두 연결 정보를 저장
        // 같은 두 마을 사이에 도로가 여러 개 있어도 모두 저장
        for (int[] info : road) {
            int a = info[0];
            int b = info[1];
            int time = info[2];

            graph.get(a).add(new Edge(b, time));
            graph.get(b).add(new Edge(a, time));
        }

        // distance[v]: 지금까지 찾은 1번 마을에서 v까지의 최단 시간
        int[] dist = new int[N + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[1] = 0;

        // 현재까지 찾은 이동시간이 가장 짧은 상태부터 꺼낸다
        PriorityQueue<State> pq = new PriorityQueue<>(
                Comparator.comparingInt((State state) -> state.distance)
        );

        pq.offer(new State(1, 0));

        while (!pq.isEmpty()) {
            State cur = pq.poll();

            // 같은 마을로 더 짧게 도착하는 경로가 이미 발견됐다면
            // 큐에 남아 있던 오래된 상태는 탐색 X
            if (cur.distance > dist[cur.village]) {
                continue;
            }

            for (Edge edge : graph.get(cur.village)) {
                // 현재 마을을 거쳐 다음 마을로 이동하는 데 필요한 시간
                int nextDist = cur.distance + edge.time;

                // 기존에 찾은 경로보다 짧을 때만 갱신
                if (nextDist < dist[edge.to]) {
                    dist[edge.to] = nextDist;
                    pq.offer(new State(edge.to, nextDist));
                }
            }
        }

        int answer = 0;

        for (int village = 1; village <= N; village++) {
            if (dist[village] <= K) {
                answer++;
            }
        }

        return answer;
    }
}