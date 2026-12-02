public class Line {
    public Point p1;
    public Point p2;
    public double len;

    public Line(Point p1, Point p2){
        this.p1 = p1;
        this.p2 = p2;
        this.len = Math.pow(Math.pow(p1.x-p2.x,2)+Math.pow(p1.y-p2.y,2),0.5);
    }
    public double lineLen(){
        return len;
    }
    public void LineMult(double value){
        len*=value;
    }
