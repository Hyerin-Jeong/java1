import java.util.Scanner;
import java.util.InputMismatchException;

public class Practice2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); //Scanner 객체 생성
        System.out.println("10명 학생의 학번과 점수 입력");

        int[] idList = new int[10]; //학생 학번
        int[] scoreList = new int[10]; //학생 점수

        //학생 정보 입력
        for (int i = 0; i < 10; i++) {
            System.out.print((i + 1) + ">>");
            while (true) {
                try { //학번, 점수 입력받기
                    idList[i] = sc.nextInt();
                    scoreList[i] = sc.nextInt();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("경고!! 정수를 입력하세요.");
                    sc.nextLine(); // 잘못된 입력 버리기
                    System.out.print((i + 1) + ">>"); // 다시 입력 안내
                }
            }
        }

        //검색 메뉴 반복
        boolean running = true;
        while (running) {
            System.out.print("학번으로 검색:1, 점수로 검색:2, 끝내려면 3>>");

            int choice = 0;
            while (true) { // 메뉴 입력 반복
                try { //choice에 정수가 입력받지 않은 경우 경고 메세지 출력, 재입력
                    choice = sc.nextInt();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("경고!! 정수를 입력하세요.");
                    sc.nextLine();
                    System.out.print("학번으로 검색:1, 점수로 검색:2, 끝내려면 3>>");
                }
            }

            switch (choice) {
                case 1: //학번 검색
                    int searchId = 0;
                    while (true) { // 학번 입력 반복
                        System.out.print("학번>>");
                        try {//정수인지 확인, 아닐 시 경고 메세지 출력, 재입력
                            searchId = sc.nextInt();
                            break;
                        } catch (InputMismatchException e) {
                            System.out.println("경고!! 정수를 입력하세요.");
                            sc.nextLine();
                        }
                    }
                    boolean foundId = false; //입력한 학번이 존재하는지 확인, 존재-> 점수 출력
                    for (int i = 0; i < idList.length; i++) {
                        if (idList[i] == searchId) {
                            System.out.println("점수: " + scoreList[i]+"점 ");
                            foundId = true;
                            break;
                        }
                    }
                    if (!foundId) { //학번이 없으면 메세지 출력
                        System.out.println(searchId + "의 학생은 없습니다.");
                    }
                    break;

                case 2: //점수 검색
                    int searchScore = 0;
                    while (true) { // 점수 입력 반복
                        System.out.print("점수>>");
                        try { //입력값 정수 여부 확인 , 아닐 시 경고메세지 출력, 재입력
                            searchScore = sc.nextInt();
                            break;
                        } catch (InputMismatchException e) {
                            System.out.println("경고!! 정수를 입력하세요.");
                            sc.nextLine();
                        }
                    }
                    boolean foundScore = false;// 입력값 존재 여부 확인
                    System.out.print("점수가 " + searchScore + "인 학생은 ");
                    for (int i = 0; i < scoreList.length; i++) {
                        if (scoreList[i] == searchScore) {
                            System.out.print(idList[i] + " ");
                            foundScore = true;
                        }
                    }
                    if (foundScore) {
                        System.out.println("입니다."); //일치 -> 입니다 출력
                    } else {
                        System.out.println("없습니다."); //불일치 -> 없습니다 출력
                    }
                    break;

                case 3: //프로그램 종료 메세지 출력, 반복문 종료
                    System.out.println("프로그램을 종료합니다.");
                    running = false;
                    break;

                default:
                    System.out.println("1, 2, 3 중에서 선택해주세요.");
                    break;
            }
        }

        sc.close(); //Scanner 객체 종료
    }
}


