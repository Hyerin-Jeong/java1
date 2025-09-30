import java.util.InputMismatchException;
import java.util.Scanner;

public class Order {
    public static void main(String [] args) {
        String[] coffee = {"핫아메리카노", "아이스아메리카노", "카푸치노", "라떼"}; //배열 초기화
        int price[] = {3000, 3500, 4000, 5000};

        System.out.print("메뉴: ");
        for (int i = 0; i < coffee.length; i++) {
            System.out.print(coffee[i] + " ");
        }

        System.out.println();

        while (true) {
            Scanner scanner = new Scanner(System.in);
            // 주문 받기
            System.out.print("주문>>");
            String menu = scanner.next();
            if(menu.equals("그만"))
                break;
            int count = 0;
            try {
                count = scanner.nextInt();
            }
            catch(InputMismatchException e) {
                System.out.println("입력 오류!");
                scanner.nextLine();
                continue;
            }
            //가격 출력
            boolean found = false;
            for (int i = 0; i < coffee.length; i++) {
                if (menu.equals(coffee[i])) { //발견
                    int cost = count * price[i];
                    System.out.println("가격은 " + cost + "입니다.");
                    found = true;
                    break;
                }
            }

            if (found == false)
                System.out.println(menu + "는 없는 메뉴입니다.");
        }
    }
}
