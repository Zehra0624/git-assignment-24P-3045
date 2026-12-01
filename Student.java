
public class Student
{
    String name;
    String rollNumber;
    double marks;

    public Student(String name, String rollNumber, double marks)
    {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public double average()
    {
        return marks;
    }

    public String grade()
    {
      if (marks >= 90)
      {
        return "A";
      }
      else if (marks >= 70)
      {
        return "B";
      }
      else if (marks >= 50)
      {
        return "C";
      }
      else
      {
        return "F";
      }
    }
}
