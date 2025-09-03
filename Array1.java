/* 
Array - Array is a collection of same datatype that is stored in contiguious memory location.
        it is a type of non-primitive data structure that is linear datastructure.

How to initialise array:-

datatype Array_name [size];
eg- int arr1 [] = new int[5];

we can also initialise array like this :
int arr[5] = {1,2,3,4,5};

Array indexing Starts from 0;

input array element by using for loop
for(int i = 0;i < arr.length;i++) {
arr[i] = sc.nextInt();
}

Printing array elemets in simple way:
arr[0] = 1;
arr[1] = 2;
arr[2] = 3;
arr[3] = 4;
arr[4] = 5;

printing array element by for loop:

for(int i =0; i < arr.length;i++) {
   System.out.println(arr[i]);
}


*/

// import java.util.Scanner;
// class Array1 {    // 
//     public static void main(String []args) {
//         Scanner sc = new Scanner(System.in);
//          System.out.println("Enter array size:");
//          int arr[] = new int[sc.nextInt()];
         
//          for(int i =0; i < arr.length;i++) {
//             System.out.println("Enter array element" + (i+1));
//             arr[i] = sc.nextInt();
//          }
//          System.out.print("[");
//          for(int i =0; i<arr.length;i++) {
//             System.out.print(arr[i]);
//             if(i != arr.length-1) {
//                 System.out.print(",");
//             }
//             else {
//                 System.out.print("]");
//             }
//          }
//     }
// }


//Reverse an array


//  import java.util.Scanner;
//  class Array1 {    
//     public static void main(String []args) {
//         Scanner sc = new Scanner(System.in);
//      System.out.println("Enter array size:");
//      int arr[] = new int[sc.nextInt()];

//      for(int i = 0; i < arr.length; i++) {
//         System.out.println("Enter array element " + (i+1));
//         arr[i] = sc.nextInt();
//      }

//      System.out.print("Original Array: [");
//      for(int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i]);
//             if(i != arr.length-1) {
//                 System.out.print(",");
//             }
//             else {
//                 System.out.print("]");
//             }
//      }

//       int start = 0;
//       int end = arr.length - 1;
//       while(start < end) {
//         int temp = arr[start];
//         arr[start] = arr[end];
//         arr[end] = temp;
//         start ++;
//         end --;
//       }           
//      System.out.println();
//    System.out.print("Reverse Array: [");
//    for(int i = 0; i <arr.length; i++) {
//     System.out.print(arr[i]);
//     if(i != arr.length-1) {
//         System.out.print(",");
//     }
//     else {
//         System.out.print("]");
//     }
//    }

// }
// }



 import java.util.Scanner;
 class Array1 {    
    public static void main(String []args) {
        Scanner sc = new Scanner(System.in);
     System.out.println("Enter array size:");
     int arr[] = new int[sc.nextInt()];

     for(int i = 0; i < arr.length; i++) {
        System.out.println("Enter array element " + (i+1));
        arr[i] = sc.nextInt();
     }
     int max = arr[0];
     int min = arr[0];
     for(int i = 0; i < arr.length; i++) {
        if(arr[i] > max){
           max = arr[i];
        }
        if(arr[i] < min) {
           min = arr[i];
        } 
    }
    System.out.println("Maximum element is: " + max);
    System.out.println("Minimum element is: " + min);
        }
 }