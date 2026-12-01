public class GradeTracker
{
    public static void main(String[] args)
    {
        Student student1 = new Student("Ali", "24P-3010", 85);
        Student student2 = new Student("Sara", "24P-3020", 90);
        Student student3 = new Student("Ahmed", "24P-3030", 78);

        System.out.println(student1.name + " Average: " + student1.average());
        System.out.println(student2.name + " Average: " + student2.average());
        System.out.println(student3.name + " Average: " + student3.average());
    }
}
