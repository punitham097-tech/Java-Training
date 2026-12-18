class Employee
{
    int id;
    String name;
    double salary;
    int age;
    
    void display()
    {
        System.out.println("Id:"+id);
        System.out.println("Nmae:"+name);
        System.out.println("salary:"+salary);
        System.out.println("Age:"+age);
    }
}

//types of inheritance
//single-one parent-one child
//multilevel-grandparent-parent-child
//mulitple inheritance-two parent having same child
//hierachial inheritance-one parent with multiple child
//hybrid inheritance

// extends:to inherit parent class to child class
class SDE extends Employee
{
    String techStack;
    int numberOfProject;

    void displaySDE()
    {
        System.out.println("Tech Stack :"+techStack);
        System.out.println("Number Of Project :"+numberOfProject);
    }

}
class Sales extends Employee
{
    void displaySales()
    {
        System.out.println("Tech Stack :"+techStack);
        System.out.println("Number Of Project :"+numberOfProject);
    }

}
class Marketing extends Employee
{
    void displayMarketing()
    {
        System.out.println("Tech Stack :"+techStack);
        System.out.println("Number Of Project :"+numberOfProject);
    }

}





class Inheritance
{
    public static void main(String[] args) 
    {
        SDE s1=new SDE();
        s1.id=1;
        s1.name="Maha";
        s1.salary=500000;
        s1.age=20;
        s1.display();

        Sales sl1=new Sales();
        sl1.id=2;
        sl1.name="Punitha";
        sl1.salary=10000000;
        sl1.age=21;
        sl1.display();

        
    }
}