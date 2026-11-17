import java.util.*;

class Solution {
    public int solution(int[] people, int limit) {
        // 원본 배열을 변경하지 않기 위해 복사 후 오름차순 정렬
        int[] sortedPeople = people.clone();
        Arrays.sort(sortedPeople);

        // 남은 사람 중 가장 가벼운 사람
        int left = 0;
        // 남은 사람 중 가장 무거운 사람
        int right = sortedPeople.length - 1;
        int answer = 0;

        while (left <= right) {
            /*
            가장 무거운 사람과 가장 가벼운 사람이 함께 탈 수 있으면
            두 사람을 같은 보트에 태움

            left < right 조건으로 서로 다른 두 사람인지 확인
            한 명만 남았다면 아래에서 그 사람만 태움
             */
            if (left < right && sortedPeople[left] + sortedPeople[right] <= limit) {
                left++;
            }

            /*
            가장 무거운 사람은 이번 보트에 반드시 탑승
            가벼운 사람과 함께 탈 수 없다면 혼자 탐
             */
            right--;
            answer++;
        }

        return answer;
    }
}