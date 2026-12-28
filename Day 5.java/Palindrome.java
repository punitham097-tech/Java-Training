import java.util.Scanner;
class Palindrome {
    public static boolean isPalindrome(int[]arr){
        Scanner sc = new Scanner(System.in);

        int left =0;
        int Right = arr.length-1;

        while(left<Right)
            if(arr[left]!=arr[Right]) return false;
        {
            left++;
            Right++;
        }

    return true;
    }
}
