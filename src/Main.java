import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args){
        Point p1 = new Point(1,2);
        Point p2 = new Point(4,5);
        Line l1 = new Line(p1,p2);
        System.out.println(l1.lineLen());
        l1.LineMult(2);
        System.out.println(l1.lineLen());
    }
}
