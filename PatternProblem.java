class PatternProblem 
{
    public static void main(String[] args) 
    {
        // int n=5;
        // for (int i=0;i<n;i++)
        // {
        //         System.out.println("*");
        //         System.out.print("  * ");
        // }
        //println-vertical
        //print-horizontal

        // int a=5;
        // for (int i=0;i<a;i++)
        // {
        //     for(int j=1;j<a;j++)
        //     {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        // int b=5;
        // for(int i=0;i<b;i++)
        // {
        //     for(int j=0;j<=i;j++)
        //     {
        //         System.out.print("*");
        //     }
        //     System.out.println("");
        // }

        // int b=10;
        // for(int i=5;i<b;i++)
        // {
        //     for(int j=5;j<=i;j++)
        //     {
        //         System.out.print("*");
        //     }
        //     System.out.print("");
        // }
        
        // int a=1;
        // int r=3;
        // int c=3;
        // for (int i=0;i<r;i++)
        // {
        //     for(int j=0;j<c;j++)
        //     {
        //         System.out.print(a+" ");
                
        //     }
        //     a++;
        //     System.out.println();
        // }

        // int a=1;
        // for(int i=0;i<3;i++)
        // {
        //     for(int j=0;j<3;j++)
        //     {
        //         System.out.print(a+" ");
        //         a++;
        //     }
        // System.out.println();
        // }


        // int q=1;
        // int t=4;
        // for(int i=0;i<t;i++)
        // {
        //     for(int j=0;j<=i;j++)
        //     {
        //         System.out.print(q+" ");
        //     }
        //     q++;
        //     System.out.println("");
        // }


        for(int i=0;i<=4;i++)
        {
            for(int j=0;j<=i;j++)
            {
                System.out.print((i+j)%2+" ");

            }
            System.out.println();
        }
    }
}






