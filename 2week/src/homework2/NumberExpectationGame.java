package homework2;

import java.util.Scanner;

public class NumberExpectationGame {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // 사용자 입력을 받기 위한 Scanner 객체 생성

        System.out.print("게임에 참여할 선수들 이름>>"); // 참가자 이름 입력 안내
        String[] names = sc.nextLine().split(" "); // 한 줄로 입력받고 공백 기준으로 분리하여 배열에 저장

        Player[] players = new Player[names.length]; // 참가자 수만큼 homework2.Player 객체 배열 생성
        for (int i = 0; i < names.length; i++) {
            players[i] = new Player(names[i]);
        }

        Player[] current = players; // 현재 라운드 참가자

        while (true) {

            for (int i = 0; i < current.length; i++) { // 현재 참가자 수 만큼 반복
                System.out.print("[" + current[i].getName() + "] 정수 선택(1~10)>> "); // 선수별 정수 선택 안내
                int num = -1; //  초기값 -1로 설정

                while (true) {
                    try {
                        num = Integer.parseInt(sc.nextLine()); // 입력받은 문자열을 정수로 변환
                        if (num < 1 || num > 10) { // 1~10 범위 벗어날 경우
                            // System.out.print("1~10 사이 정수를 입력하세요 >> "); // 안내 메세지
                            continue; // 다시 입력 반복
                        }
                        break; // 정상 범위이면 루프 종료
                    } catch (NumberFormatException e) { // 숫자가 아닌 경우 예외 처리
                        System.out.print("정수를 입력하세요 >> ");
                    }
                }
                current[i].setNumber(num); // homework2.Player 객체에 선택한 수 저장
                current[i].setCount(0); // 맞춘 개수 초기화
            }

            int[] randomNums = new int[15]; // 랜덤 숫자 15개 저장할 배열

            for (int i = 0; i < 15; i++) {
                randomNums[i] = (int) (Math.random() * 10) + 1; // 1~10 랜덤 숫자 생성
                System.out.print(randomNums[i] + " "); // 생성된 숫자 출력
            }


            for (int i = 0; i < current.length; i++) { // 각 참가자의 선택 숫자와 랜덤 숫자 비교
                int choice = current[i].getNumber(); // 선수 선택 숫자 가져오기
                int cnt = 0; // 맞춘 개수 0으로 초기화
                for (int j = 0; j < randomNums.length; j++) { // 랜덤 숫자 배열 반복
                    if (randomNums[j] == choice) { // 선택 숫자와 같으면
                        cnt++; // 개수 증가
                    }
                }
                current[i].setCount(cnt); // 맞춘 개수 homework2.Player 객체에 저장
            }

            System.out.println();

            for (int i = 0; i < current.length; i++) {
                System.out.println("[" + current[i].getName() + "] 맞춘 개수: " + current[i].getCount()); // 각 선수 결과 출력
            }

            int min = Integer.MAX_VALUE; // 최소 맞춘 개수를 찾기 위해 초기값 최대 정수로 설정
            for (int i = 0; i < current.length; i++) {
                if (current[i].getCount() < min) { // 현재 선수 개수가 최소보다 작으면
                    min = current[i].getCount();
                }
            }

            java.util.ArrayList<Player> losers = new java.util.ArrayList<>(); // 패자 후보를 저장할 리스트
            for (int i = 0; i < current.length; i++) {
                if (current[i].getCount() == min) { // 최소 개수와 같은 선수는 패자 후보
                    losers.add(current[i]); // 리스트에 추가
                }
            }

            System.out.print("현재 패자들: "); // 현재 패자 후보 안내
            for (Player p : losers) {
                System.out.print(p.getName() + " "); // 후보 이름 출력
            }
            System.out.println(); // 줄바꿈

            if (losers.size() == 1) { //패자가 한 명일 경우
                System.out.println("최종 패자는 " + losers.get(0).getName() + "입니다."); // 최종 패자 출력
                break;  // while 루프 종료
            } else { // 패자가 여러 명이면
                System.out.println("패자 후보가 " + losers.size() + "명이라 다시 진행합니다.");
                current = losers.toArray(new Player[0]); // 다음 라운드 참가자로 패자 후보 배열 설정
                System.out.println();
            }

        }  // while 루프 끝

        sc.close(); // Scanner 객체 닫기
    }
}


class Player {
    private String name; // 선수 이름
    private int num; // 선택한 숫자
    private int count; // 맞춘 개수

    public Player(String name) {
        this.name = name; // 이름 초기화
        this.count = 0; // 맞춘 개수 초기화
    }

    public String getName() { // 이름 리턴
        return name;
    }

    public void setNumber(int num) { // 선택한 숫자 설정
        this.num = num;
    }

    public int getNumber() { // 선택한 숫자 리턴
        return num;
    }

    public int getCount() { // 맞춘 개수 리턴ㅁ
        return count;
    }

    public void setCount(int count) { // 맞춘 개수 설정
        this.count = count;
    }
}

//