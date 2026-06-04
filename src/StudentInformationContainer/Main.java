package StudentInformationContainer;

public class Main{
    public static void main(String[]args){
        Student<String> s1= new Student<String>("fanny",44,66.7);
        System.out.println(s1.save("5"));
        Student<String> s2=new Student<>("eric",42,44.3);
        System.out.println(s2.save("4"));
    }
}
