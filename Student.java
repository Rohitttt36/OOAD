public class Student extends Person {
    private String cource;
    public Student(String name,String address,String cource){
        super(name,address);
        this.cource=cource;
        System.out.println("This is the constructor of Student class");
    }
    public String toString(){
        return super.toString() + ", Course: " + cource;
    }
}
