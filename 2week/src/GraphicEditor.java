import java.util.Scanner;

abstract class Shape {
    private Shape next;
    public Shape() {next = null;}
    public void setNext(Shape obj) {next = obj;}
    public Shape getNext() {return next;}
    public abstract void draw(); //추상 메소드
}

class Shape extends Line {
    public void draw() { // draw 메소드 구현
        System.out.println("Line");  // 도형 이름 출력
    }
}
class Shape extends Rect {
    public void draw() { // draw 메소드 구현
        System.out.println("Rect");  // 도형 이름 출력
    }
}
class Shape extends Circle {
    public void draw() { // draw 메소드 구현
        System.out.println("Circle");  // 도형 이름 출력
    }
}


public class GraphicEditor {

    private Scanner sc;

    public GraphicEditor() {
        sc = new Scanner(System.in);
    }

    public void insert() { //(1)삽입 메소드
        System.out.println("Line(1), Rect(2), Circle(3)>>");
        int n = sc.nextInt();
        Shape obj = null;  //Shape 타입 변수

        switch (n) {
            case 1:
                obj = new Line();
                break;
            case 2:
                obj = new Rect();
                break;
            case 3:
                obj = new Circle();
                break;
            default:  //1,2,3이 아닌 경우 오류 메세지 출력
                System.out.println("잘못된 입력입니다.");
                return;
        }

    }

    //삭제(2) 메소드
    public void delete() {
    }


    //모두 보기(3) 메소드
    public void showAll() {
    }


    //프로그램 실행 메소드
    public void run() {
        System.out.println("그래픽 에디터 Beauty Graphic Editor를 실행합니다.");
        while(true) {
            int n = sc.nextInt(); //메뉴 선택 입력
            switch (n) {
                case 1: insert(); break; //(1)삽입
                case 2: delete(); break; //(2)삭제
                case 3: showAll(); break; //(3)모두 보기
                case 4: //(4)종료
                    System.out.println("Beauty Graphic Editor를 종료합니다.");
                    sc.close(); //Scanner 닫기
                    return; //프로그램 종료
                default: //1,2,3이 아닐 경우 오류 메세지 출력
                    System.out.println("잘못된 입력입니다.");
            }
         }

    }
    public static void main(String[] args) {
        GraphicEditor ge = new GraphicEditor(); // 그래픽 에디터 객체 생성
        ge.run(); // 실행
    }

}