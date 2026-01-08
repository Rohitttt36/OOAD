public class Teacher extends Person {
    private String department;
    public Teacher(String name, String address, String department){
        super(name, address);
        this.department = department;
        System.out.println("This is the constructor of Teacher class");
    }
    public String toString(){
        return super.toString() + ", Department: " + department;
    }
}
