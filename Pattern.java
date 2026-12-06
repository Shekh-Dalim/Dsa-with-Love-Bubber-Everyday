/*  ##################################################################

Q: Solid Square Pattern

* * * 
* * * 
* * * 

*/

// public class Pattern {
//     public static void main(String args[]){
//         int n = 3;
//         for(int r = 1; r <= n; r++){
//             for(int c = 1; c<= n; c++){
//                 System.out.print("* ");
//             }
//             // Move to next line
//             System.out.println();
//         }
//     }
// }



/* ##################################################################

Q: Solid Square Pattern

* * * * *
* * * * *
* * * * *

*/

// public class Pattern {
//     public static void main(String args[]){
//         int n = 3;
//         for(int r = 1; r <= n; r++){
//             for(int c = 1; c<= n + 2; c++){
//                 System.out.print("* ");
//             }
//             // Move to next line
//             System.out.println();
//         }
//     }
// }




/*  ################################################################## 

Q: Solid right angle traingle Pattern

* 
* * 
* * * 
* * * *
* * * * *

*/

// class Pattern{
//     public static void main(String args[]){
//         int n = 5;
//         for(int r = 1; r<= n; r++){
//             for(int c = 1; c <= r; c++){
//                 System.out.print("* ");
//             }
               // Move to next line
//             System.out.println();

//         }
//     }
// }


/*  ################################################################## 

Q: Solid Inverse right angle traingle Pattern


* * * * *
* * * * 
* * * 
* * 
* 

*/

class Pattern{
    public static void main(String args[]){
        int n = 5;
        for(int r = 1; r<= n; r++){
            for(int c = 1; c <= n - r + 1; c++){
                System.out.print("* ");
            }
            //Move to next line
            System.out.println();

        }
    }
}







/*  ################################################################## 

Q4: Solid Rombus Pattern

          * * * * *
        * * * * *
      * * * * *
    * * * * *
  * * * * *

*/

// class Pattern{
//     public static void main(String args[]){
//         int n = 5;

//         for(int r = 1; r <= 5; r ++){

//             // For space
//             for(int s = 1; s <= n-r; s++){
//                 System.out.print(" ");
//             }

//             // for star
//             for(int c = 1; c<= n; c++){
//                 System.out.print(" *");
//             }

//             // Move to next line
//             System.out.println();

//         }

//     }
// }









/*  ################################################################## 

Q3: Solid right angle traingle Pattern

* 
* * 
* * * 
* * * *
* * * * *

*/


