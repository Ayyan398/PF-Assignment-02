package decimaltobinary;


// part A ( conversion in binary)
// import java.util.Scanner;
// public class binarytodecimal {
//     public static void main(String[] args) {
//         Scanner read=new Scanner(System.in);

//         System.out.print("Enter number for conversion in binary: ");
//         int number=read.nextInt();

//         int[] binary=new int[32];
//         int index=0;
       
//         while(number>0){
//             binary[index]=number%2;
//             number=number/2;
//             index++;
//         }

//         System.out.print("Binary number= ");
//         for(int i=index-1;i>=0;i--){
//             System.out.print(binary[i]);
//         }
//         read.close();
       
//         }
        
//     }
    


//part B  ( function to convert into binary )

// import java.util.Scanner;
// public class decimaltobinary {


//     public static int[] decimaltobinary(int number){
//     int[] binary=new int[32];
//     int index=0;
//         while(number>0){
//             binary[index]=number%2;
//             number=number/2;
//             index++;
//         }
//         return binary;
//     }

//     public static void main(String[] args) {
//         Scanner read=new Scanner(System.in);
//         System.out.print("Enter number for conversion in binary: ");
//         int number=read.nextInt();


//         int[] result=decimaltobinary(number);
//         System.out.print("Binary number= ");


//         boolean start=false;
//         for(int i=result.length-1;i>=0;i--){
//             if(result[i]==1)
//             start=true;
            
//             if(start)
//             System.out.print(result[i]);
//         }
//         read.close();

//     }
// }



//part c ( return a string)

import java.util.Scanner;
public class decimaltobinary {


    public static String decimaltobinary(int number){
        String remainder="";
        int binary;
        while(number>0){
            binary=number%2;
            remainder=binary+remainder; // to attach the binary to string
            number=number/2;
            
        }
        return String.valueOf(remainder);
    }

    public static void main(String[] args) {
        Scanner read=new Scanner(System.in);
        System.out.print("Enter number for conversion in binary: ");
        int number=read.nextInt();

        String result=decimaltobinary(number);
        System.out.print("converted number= "+ result);

        read.close();
        }

    }


