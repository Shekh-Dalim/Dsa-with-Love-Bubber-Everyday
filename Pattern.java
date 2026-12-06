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

// class Pattern{
//     public static void main(String args[]){
//         int n = 5;
//         for(int r = 1; r<= n; r++){
//             for(int c = 1; c <= n - r + 1; c++){
//                 System.out.print("* ");
//             }
//             //Move to next line
//             System.out.println();

//         }
//     }
// }







/*  ################################################################## 

Q: Solid Rombus Pattern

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

Q: Solid Pyramid Pattern

     * 
   * * * 
  * * * * *
* * * * * * *

*/

// class Pattern{
//     public static void main(String args[]){
//         int n = 5; 

//         for(int r = 1; r <= n; r++){
            
//             // space
//             for(int s = 1; s <= n - r ; s++){
//                 System.out.print("  ");
//             }

//             // Star
//             for(int c = 1; c <= 2*r-1; c++){
//                 System.out.print(" *");
//             }

//             System.out.println();


//         }
//     }
// }


/*  ################################################################## 

Q: Solid Pyramid Pattern

* * * * * * *
  * * * * *
    * * * 
      * 

*/

// class Pattern{
//     public static void main(String args[]){
//         int n = 4; 

//         for(int r = 1; r <= n; r++){
            
//             // space
//             for(int s = 1; s <= r - 1 ; s++){
//                 System.out.print("  ");
//             }

//             // Star
//             for(int c = 1; c <= 2 * (n-r) + 1; c++){
//                 System.out.print(" *");
//             }

//             System.out.println();


//         }
//     }
// }






/*  ################################################################## 

Q3: Solid hollow rectangle Pattern

* * * * * * 
*         *
*         *
* * * * * * 

*/

// class Pattern {
//     public static void main(String[] args) {
//         int rNum = 4;
//         int cNum = 6;

//         for (int r = 1; r <= rNum; r++) {
//             for (int c = 1; c <= cNum; c++) {
//                 if ((r == 1 || r == rNum) || (c == 1 || c == cNum)) {
//                     System.out.print("* ");
//                 } else {
//                     System.out.print("  ");
//                 }
//             }
//             System.out.println();
//         }
//     }
// }



/*  ################################################################## 

Q: Solid  Pattern

* 
* * 
*   * 
*     *
* * * * *

*/

class Pattern{
    public static void main(String args[]){
        int n = 5;
        for(int r = 1; r<= n; r++){
            for(int c = 1; c <= r; c++){

                if(c == 1 ||  r == n || r == c ){ // If row last and colum fast and r ==c means diagonal the * other wise sapce
                    
                    System.out.print("* ");

                }
                else{
                    System.out.print("  ");

                }

            }
            
            //Move to next line
            System.out.println();

        }
    }
}



/*  ################################################################## 

Q: Solid  Pattern

* 
* * 
* * * 
* * * *
* * * * *

*/


