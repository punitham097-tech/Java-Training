import java.util.Scanner;

class Array2D{
    public static void main(String args[])
    {
        //1D array : questions based on 1D array

        //2D array:
        //contains elements in table order
        //row and column order


        //declaration
        //data_type arryName[][]=new data_type[row][columns];
        int mat[][] = new int[3][4];

        Scanner sc = new Scanner(System.in);

        for(int i = 0; i < 3; i++) // will point rows
        {
            for(int j = 0; j < 4; j++) //will  point column
            {
                System.out.println("Index : "+i+" "+j);
                mat[i][j]=sc.nextInt();
            }
        }
    }
}