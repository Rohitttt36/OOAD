public class Result {
    private static int[] marks={85, 90, 78, 92, 88};
    public static void main(String[] args) {
        float total=0;
        float percentage=0;
        for(int i=0;i< marks.length;i++){
            total += marks[i];
            percentage = (total/marks.length);
        }
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage + "%");
        if (percentage<60){
            System.out.println("Student is Fail");
        }else{
            System.out.println("Student is Pass");
        }
        
    }
}
