class Student
{ //data member,properties,feature,attributes
    int id;
    String name;
    float cgpa;
    char grade;
    String dept;

    //behaviour
    boolean isAttendingClass(boolean ans)
    {
        return ans;

    }
    void dsplayDetails()
    {
        System.out.println("ID : "+id);
        System.out.println("NAme : "+name);
        System.out.println("Grade : "+grade);
        System.out.println("cgpa : "+cgpa);
        System.out.println("dept : "+dept);
    }
}

class ClassNObject

{
    public static void main(String[] args) 
    {
        //syntax
        // className objectNAme=new className();
        Student s1=new Student();
        s1.id=1;
        s1.name="Maha";
        s1.cgpa=8.2f;
        s1.grade='A';
        s1.dept="AI&DS";
        System.out.println(""+s1.isAttendingClass(true));
        s1.dsplayDetails();
        Student s2=new Student();
        s2.id=2;
        s2.name="Lakshmi";
        s2.cgpa=9.6f;
        s2.grade='O';
        s2.dept="EEE";
        System.out.println(""+s2.isAttendingClass(true));
        s2.dsplayDetails();
    }

    //Main class Name will be Employee
    //Create a class having more Employee
    //properties- id, email, name, address, phone, dept
    //behaviour - printDetails(), islogin()
    


}