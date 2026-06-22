package juneProject;
class Student
{
    int id;
    String name;

    Student(int id,String name)
    {
        this.id=id;
        this.name=name;
    }

    void display()
    {
        System.out.println("ID : "+id);
        System.out.println("Name : "+name);
    }
}
public class App {
	
	public static void main(String[] args) {
		Student s1=new Student(101,"Nathan");
        Student s2=new Student(102,"John");

        System.out.println("Student Details");

        s1.display();
        s2.display();
	}

}
