
class Recursion{

    static void counting(int n)
    {
        //base case
        if (n==0) return;
        //recursive case
        counting(n-1);

        System.out.println(n+" ");
    }

    public static void main(String[] args) {
        int n=10;
        counting(n);
    }

}
