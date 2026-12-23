import java.util.*;

class Solution {
    public int solution(int[] arr) {
        // 숫자 하나의 최소공배수는 자기 자신
        int answer = arr[0];

        for (int i = 1; i < arr.length; i++) {
            /*
            answer은 지금까지 처리한 숫자들의 최소공배수
            다른 숫자와의 최소공배수를 구하면
            그 숫자까지 포함한 전체 최소공배수가 됨

            곱셈 전 나눗셈을 수행해 중간 계산값을 줄임
             */
            answer = answer / gcd(answer, arr[i]) * arr[i];
        }

        return answer;
    }

    private int gcd(int a, int b) {
        /*
        유클리드 호제법:
        gcd(a, b) = gcd(b, a % b)

        두 수를 (나누는 수, 나머지)로 반복해서 바꿈
        나머지가 0이 되면 마지막으로 나눈 수가 최대공약수
         */
        while (b != 0) {
            int remainder =  a % b;
            a = b;
            b = remainder;
        }

        return a;
    }
}