package StudentInformationContainer;

public class Student <T>{
    private T name;
    private int age;
    private double GPA;

    public Student(T name, int age, double GPA) {
        this.name = name;
        this.age = age;
        this.GPA = GPA;
    }
    public T save(T value){
        return value;
    }
    public void displaygarde(){
        if(GPA>70){
            System.out.println("pass");
        }else{
            System.out.println("fails");
        }
    }
    public void retrieve(){
        System.out.println("Name:"+ name );
        System.out.println("AGE:"+ age);
        System.out.println("GPA:"+ GPA);
    }
}
