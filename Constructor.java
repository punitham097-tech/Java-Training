class Employee
{
    //id,name,salary,age are global variable
    
    int id;
    String name;
    double salary;
    int age;

    //default constructor

    public Employee() 
    {
        System.out.println("Employee object is created");
    }

    //i,s,n,a are local varaible

    Employee(int i,String n,double s,int a)
    {
        id=i;
        name=n;
        salary=s;
        age=a;

    }
    public void display()
    {
        System.out.println("Name:"+name);
        System.out.println("ID: "+id);
        System.out.println("salary: "+salary);
        System.out.println("Age: "+age);
    }
}
class Constructor
{
    public static void main(String[] args) 
    {
        Employee e1=new Employee();
        Employee e2=new Employee(2,"Punitha",500000,25);
        Employee e3=new Employee();
        e2.display();    
    }
}







