public class ColorPoint2 extends Point{
    private String color;
    public ColorPoint2() {
        this(0,0, "WHITE");
    }
    public ColorPoint2(int x, int y) {
       this(x,y,"BLACK");
    }

    public ColorPoint2(int x, int y, String color) {
        super(x,y);
        this.color = color;
        System.out.println("...의 점이 생성되었습니다.");
    }

    public void set(String color) {
        this.color = color;
    }

    public void set(int x, int y) {
        move(x,y);
    }
    public double getDistance(ColorPoint2 p) {
        return Math.sqrt((p.getX()- getX()) * (p.getX()- getX()) + (p.getY()- getY()) * (p.getY()- getY()));
    }

    @Override
    public String toString() {
        return color + "색의 (" + getX() + "," + getY() + ")의 점";
    }
    public static void main(String[] args) {
        ColorPoint2 zeroPoint = new ColorPoint2();
        System.out.println(zeroPoint.toString() + "입니다.");

        ColorPoint2 cp = new ColorPoint2(10,10,"RED");
        cp.set("BLUE");
        cp.set(10,20);
        System.out.println(cp.toString() + "입니다.");

        ColorPoint2 thP = new ColorPoint2(100,100);
        System.out.println("cp에서 임계점까지의 거리는" + cp.getDistance(thP));

    }
}
