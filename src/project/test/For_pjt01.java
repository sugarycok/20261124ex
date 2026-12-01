package project.test;

public class For_pjt01 {

    public static void main(String[] args) {

        // 구구단 제목 출력
        for(int i = 2; i < 10; i++) {
            System.out.printf("==== %d단 ====\t", i);
        }

        System.out.println(); // 제목 출력 후 줄바꿈

        // 중첩 for문을 이용한 구구단 출력
        for(int j = 1; j < 10; j++) {

            for(int i = 2; i < 10; i++) {
                System.out.printf("%d * %d = %2d\t", i, j, (i * j));
            }

            System.out.println(); // 한 행 출력 후 줄바꿈
        }
    }
}