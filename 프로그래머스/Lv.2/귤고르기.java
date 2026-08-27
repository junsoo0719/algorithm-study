import java.util.*;

class Solution {
    public int solution(int k, int[] tangerine) {
        // key: 귤 크기, value: 해당 크기의 귤 개수
        Map<Integer, Integer> countBySize = new HashMap<>();

        for (int size : tangerine) {
            countBySize.put(size, countBySize.getOrDefault(size, 0) + 1);
        }

        // 실제 크기 값은 필요 없고, 크기별 개수만 비교
        List<Integer> counts = new ArrayList<>(countBySize.values());

        // 한 종류에서 많이 고를 수 있도록 개수를 내림차순 정렬
        counts.sort(Comparator.reverseOrder());

        int selected = 0;
        int answer = 0;

        for (int count : counts) {
            selected += count;
            answer++;

            /*
            현재까지 선택한 종류들로 k개 이상을 확보했다면 종료
            마지막 종류에서는 필요한 개수만 골라 정확히 k개를 채울 수 있음
             */
            if (selected >= k) {
                return answer;
            }
        }

        // k가 전체 귤 개수 이하이므로 반복문 안에서 반드시 반환됨
        return answer;
    }
}