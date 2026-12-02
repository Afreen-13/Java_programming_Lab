
class Person
{
    String name;
    int age;
    void displyperson()
    {
        System.out.println("name="+name);
        System.out.println("Age="+age);
    }
    void display()
    {
        System.out.println("This is Person");
    }

}

class Student extends Person
{
    int rollno;
    String course;
     
    void displyStudent()
    {
        System.out.println("Roll no="+rollno);
        System.out.println("Course="+course);

    }
    void display()
    {
        System.out.println("This is Student");
    }
}

public class Main1
{
    public static void main (String [] args)
    {
        Student s1=new Student();
        s1.name="Afreen";
        s1.course="B.tech";
        s1.age=18;
        s1.rollno=30;
        s1.displyperson();
        s1.displyStudent();
        s1.display();
        Person p1= new Person();
        p1.display();


    }
}