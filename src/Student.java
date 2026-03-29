public class Student {
    String name;
    int grade;

    public Student(String name, int grade)
    {
        this.name = name;
        this.grade = grade;
    }

    public Student(String name)
    {
        this.name = name;
        grade = 0;
    }


    public void display()
    {
        System.out.println("Name :"+ name);
        System.out.println("Grade :" + grade);
    }

}
