import java.util.Scanner;
public class Multipleof3 {
    public static void main(String args []) {
        Scanner scanner = new Scanner(System.in);
        //정수 배열 생성
        int x[] = new int [10]; //int x[];

        //10개 정수 읽어들이기
        System.out.println("양의 정수 10개 입력>>");
        for (int i = 0; i<x.length; i++) {
            int n = scanner.nextInt();
            x[i] = n;
        }

        //10개 정수 출력. 읽은 것 확인
        for(int i =0; i<x.length; i++) {
            System.out.print(x[i] + " ");
        }

        //3의 배수 출력
        for (int i = 0; i<x.length; i++) {
            if(x[i] % 3 == 0) {
                System.out.print(x[i] + " ");
            }
        }


        scanner.close();
    }
}