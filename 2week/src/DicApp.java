import java.util.Scanner;

class Dictionary {

    private Dictionary() { }
    private static String [] kor = {"사랑", "아기", "돈", "미래", "희망"};
    private static String [] eng = {"love", "baby", "money", "future", "hope"};
    public static int length() { return kor.length; }
    //word를 영단어로 리턴. 단어를 찾지 못할 때 null 리턴
    public static String kor2Eng(String word) {
        for (int i = 0; i<kor.length; i++) {
            if(kor[i].equals(word)) { //word를 사전에서 발견
                return eng[i];
            }
        }
        return null; //사전에 발견하지 못할 경우 null 리턴
    }

}

public class DicApp {
    private String name;

    public DicApp(String name) {
        this.name = name;
    }

    public void run() {
        //Dictionary dic = new Dictionary();
        System.out.println(name + "을 시작합니다.");
        System.out.println("총 단어 개수는 " + Dictionary.length());
        Scanner scanner = new Scanner(System.in);

        // 그만이 입력될 때까지 한글을 입력받아 영어로 출력하는 루프
        while(true) {
            System.out.println("한글 단어>>");
            String word = scanner.next();
            if (word.equals("그만"))
                break; //while 루프 벗어나기
            String engWord = Dictionary.kor2Eng(word);
            if(engWord == null) {
                System.out.println(word + "는 저의 사전에 없습니다.");
            }
            else {
                System.out.println(word + "는 " + engWord);
            }
        }
    }

    public static void main(String[] args) {
        DicApp app = new DicApp("한영단어검색 프로그램");
        app.run();


    }


}