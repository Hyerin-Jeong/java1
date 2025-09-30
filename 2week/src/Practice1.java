import java.util.Scanner;
public class Practice1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in); //Scanner 객체 생성

        System.out.print("나이를 입력하세요>> ");  //나이 입력
        int age = input.nextInt();  //int 타입으로 리턴한 값 age에 저장

        if (age <= 0) {  //나이가 음수일 경우 메세지 출력 후 프로그램 종료
            System.out.println("잘못된 입력입니다.");
            input.close();
            return;

        }

        int redCandle = age /10;  //10살마다 빨간 초 1개 필요
        int remain = age % 10;   //빨간 초로 채우지 못한 나머지 나이 -> remain에 저장
        int blueCandle = remain /5; //remain에서 5살마다 파란 초 1개 필요
        int yellowCandle = remain % 5; //5로 나눈 나머지, 즉 남은 나이 만큼 노란 초 필요

        int total = redCandle + blueCandle + yellowCandle; //필요한 초 합계 계산


        //출력문
        System.out.print("빨간 초 "+ redCandle+ "개, 파란 초 " + blueCandle +"개, 노란 초 "+yellowCandle + "개. ");
        System.out.println("총 " +total + "개가 필요합니다.");

        input.close();
    }
}

