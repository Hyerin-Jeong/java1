import java.util.Scanner;

class Player {
    private String name; //참가자 이름

    public Player(String name) {
        this.name = name;
    }

    public String getName() { return name;} //getter
    //public void setName(String name) {this.name = name;}
}

public class Game {
    private String name; //게임의 이름
    private Player players [] = null;
    private Scanner scanner = new Scanner(System.in);
    public Game(String name) { //생성자
        this.name = name; //게임 이름 저장
    }

    private void createPlayers(int n) {
        players = new Player [n]; //배열 생성
        for(int i = 0; i<n; i++) {
            System.out.print("이름>>");
            String name = scanner.next();
            players[i] = new Player(name);
        }
    }

    private void echo() {  //잘 실행되는지 확인하는 함수
        for(Player p : players) {
            System.out.println(p.getName());
        }
    }

    //word의 첫글자와 userWord의 끝글자가 같으면 성공
    private boolean isSuccess(String lastWord, String userWord) {
        char firstChar = userWord.charAt(0);
        int len = lastWord.length();
        char lastchar = lastWord.charAt(len-1);
        if(firstChar == lastchar)
            return true;
        else
            return false;

    }
    public void run() {

        System.out.println(name + "의 게임을 시작합니다.");
        System.out.print("인원?");
        int n = scanner.nextInt(); //참가자 수 입력
        createPlayers(n); //참가자 n명의 객체 생성
        //echo();  잘 실행됐는지 확인되어서 굳이 넣을 필요x

        String lastWord = "아버지";
        System.out.println("시작하는 단어는 " + lastWord);

        //무한루프 돌며 게임 진행, 실패한 사람 존재할때까지 진행
        int i = 0; //인덱스. 참가자 순
        while(true) {
            System.out.print(players[i].getName() + ">>");
            String userWord = scanner.next();
            if(!isSuccess(lastWord, userWord)) { //실패
                System.out.println(players[i].getName()+ "이 졌습니다.");
                break; //게임 종료
            }
            lastWord = userWord;
            i++;
            i %= players.length;
        }
    }


    public static void main(String[] args) {
        Game game = new Game("한성 끝말잇기");
        game.run(); //게임 시작
    }
}
