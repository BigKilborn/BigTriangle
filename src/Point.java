public class Point {
    public double x;
    public double y;

    public Point(double x, double y){
        this.x = x;
        this.y = y;
    }
    public double distanceFromOrigo(){
        return Math.pow(Math.pow(x,2)+Math.pow(y,2),0.5);
    }
    public void moveHorizontal(int length){
        this.x += length;
    }
    public void moveVertical(int length){
        this.y += length;
    }
}
