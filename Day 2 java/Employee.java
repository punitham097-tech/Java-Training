
class Employee {

    int id;
    String email;
    String name;
    String address;
    long phone;
    String dept;

    boolean isLogin(boolean ans) {
        return ans;
    }

    void printDetails() {
        System.out.println("Employee Details");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Address: " + address);
        System.out.println("Phone: " + phone);
        System.out.println("Department: " + dept);
    }

    public static void main(String[] args) {

        Employee i1 = new Employee();

        i1.id = 1;
        i1.name = "Punitha";
        i1.email = "punitha123@gmail.com";
        i1.address = "Krishnagiri";
        i1.phone = 9876598765L;
        i1.dept = "AI";

        i1.printDetails();

        boolean result = i1.isLogin(true);

        System.out.println("Login Status: " + result);
    }
}
