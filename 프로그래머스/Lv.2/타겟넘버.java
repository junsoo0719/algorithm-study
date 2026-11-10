import java.util.*;

class Solution {
    public int solution(int[] numbers, int target) {
        // 아직 사용한 숫자가 없으므로 인덱스 0, 합계 0부터 시작
        return dfs(numbers, target, 0, 0);
    }

    private int dfs(int[] numbers, int target, int index, int sum) {
        /*
        index: 다음에 사용할 숫자의 인덱스
        sum: index 이전 숫자들에 더하기 또는 빼기를 적용한 설계

        반환값: 현재 상태에서 남은 숫자를 모두 사용했을 때
                최종 합계가 target이 되는 방법의 수
         */

        // 모든 숫자를 사용한 경우에만 최종 합계를 판정
        if (index == numbers.length) {
            // 성공한 선택 경로는 1가지, 실패한 경로는 0가지로 계산
            return sum == target ? 1 : 0;
        }

        // 현재 숫자를 더하는 경우 탐색
        int plusCount = dfs(numbers, target, index + 1, sum + numbers[index]);

        // 현재 숫자를 빼는 경우 탐색
        int minusCount = dfs(numbers, target, index + 1, sum - numbers[index]);

        // 두 선택은 서로 다른 방법이므로 각각의 성공 횟수를 합침
        return plusCount + minusCount;
    }
}