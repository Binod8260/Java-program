class Student
{
    int roll;
    String name;
    int marks;
}
public class Info {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.roll = 23;
        s1.name = "Binod";
        s1.marks = 89;

        Student s2 = new Student();
        s2.roll = 24;
        s2.name = "Suni";
        s2.marks = 85;

        Student s3 = new Student();
        s3.roll = 22;
        s3.name = "Ritu";
        s3.marks = 84;

        Student students[] = new Student[3];
        students[0] = s1;
         students[1] = s2;
          students[2] = s3;

          for(int i = 0; i<students.length;i++){
            System.out.println(students[i].name + students[i].roll);
          }
    }
}
