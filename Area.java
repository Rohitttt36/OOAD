public class Area {
    public float calcArea(int length, int breadth){
        return length * breadth;
    }   
    public float parameter(int length, int breadth){
        return 2 * (length + breadth);
    }
    public static void main(String[] args) {
        Area area = new Area();
        System.out.println("Area: " + area.calcArea(5, 10));
        System.out.println("Perimeter: " + area.parameter(5, 10));
    }
}