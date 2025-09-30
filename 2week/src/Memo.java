public class Memo {
    private static int count = 0;
    public static int totalCount() {return count;}

    private String name;
    private String time;
    private String content;

    public Memo(String name, String time, String content) {
        this.name = name;
        this.time = time;
        this.content = content;
        count++;
    }

    public void show() {
        System.out.println(name + ", " + time + " " + content);
    }


    public boolean isSameName(Memo b) {
        if(this.name == b.name)
            return true;
        else return false;
    }

    /*getName 사용할 경우
        if(this.getName().equals(b.getName()))
            return true;
        else
            return false;
        */
    public String getName() { return name;}

    public int length() {return content.length();}



    public static void main(String[] args) {
        Memo a = new Memo("유송연", "10:10", "자바과제 있음");
        Memo b = new Memo("박채원", "10:15", "시카고로 어학 연수");
        Memo c = new Memo("김경미", "11:30", "사랑하는 사람");

        a.show();
        if(a.isSameName(b)) System.out.println("동일한 사람");
        else System.out.println("아니요");

        System.out.println(c.getName() + "이 작성한 메모 길이는 " + c.length());
        System.out.println(Memo.totalCount());  //System.out.println(c.totalCount()); 와 동일


    }
}