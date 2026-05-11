package JavaBasics;

public class VariableScope
{

    String name = "Alice";
    int age = 20;
    static String course = "Java";

    public static void main(String[] args)
    {
        int a = 30;
        VariableScope s = new VariableScope();

        System.out.println("The name is : "+s.name);
        System.out.println("Age is : "+s.age);
        System.out.println("The course : "+course);
        System.out.println(a);

        s.display();
    }

    public  void  display()
    {
        System.out.println("Hello world My Course : "+course);
    }
}
