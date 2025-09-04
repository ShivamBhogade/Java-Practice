/*
Kadane's Algorithm - we use kadane's algorithm to find the maximum sum in the sub array of the given array
                     it takes only O(n) complexity to run the program (in leetcode);
                     first we have to initialise array
                     then take user inputs ;
                     and to solve this we have to inialise two variables that is sum = 0;
                     and CurrentMax = arr[0];
                     the for loop should run from index 0 to n-> i.e arr.length;
                     in for loop add sum and array value that is present in current array index
                     i.e sum = sum + arr[i];
                     CurrentMax = Math.max(CurrentMax,sum)
                     if sum is in munus then we have to reinitiase the sum = 0;
                     i.e sum = 0;
                     and print CurrentMax value;

*/

import java.util.Scanner;
class KadaneArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int arr[] = new int[sc.nextInt()];
        for(int i =0; i < arr.length; i++) {
            System.out.println("Enter array element " + (i+1));
            arr[i] = sc.nextInt();
        }

        int sum = 0;
        int CurrentMax = arr[0];
        for(int i = 0;i < arr.length; i++) {
            sum +=arr[i];
            CurrentMax = Math.max(CurrentMax,sum);
            if (sum < 0){
                sum = 0;
            }
        }
        System.out.println("Maximum sum of subarray is :" + CurrentMax);
       
    
    }
}