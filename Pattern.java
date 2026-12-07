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

Q: Solid  Pattern

* 
* * 
*   * 
*     *
* * * * *

*/

// class Pattern{
//     public static void main(String args[]){
//         int n = 5;
//         for(int r = 1; r<= n; r++){
//             for(int c = 1; c <= r; c++){

//                 if(c == 1 ||  r == n || r == c ){ // If row last and colum fast and r ==c means diagonal the * other wise sapce
//                     System.out.print("* ");
//                 }
//                 else{
//                     System.out.print("  ");
//                 }
//             }        
//             //Move to next line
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

Q: Solid  Pattern

    * 
   * * 
  *   * 
 *     *
* * * * *

*/

// class Pattern{
//     public static void main(String args[]){
//         int n = 5; 

//         for(int r = 1; r <= n; r++){
            
//             // space
//             for(int s = 1; s <= n - r ; s++){
//                 System.out.print(" ");
//             }

//             // Star
//             for(int c = 1; c <= r; c++){
//                 if(c == 1 || c == r  || r == n  ){
//                     System.out.print("* ");
//                 }
//                  else {
//                     System.out.print("  ");
//                 }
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

Q: Solid Piramid Pattern

      * 
    * * * 
  * * * * *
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
//             for(int s = 1; s <= n - r ; s++){
//                 System.out.print("  ");
//             }

//             // Star
//             for(int c = 1; c <= 2*r-1; c++){
//                 System.out.print(" *");
//             }

//             System.out.println();


//         }

//         for(int r = 1; r <= n; r++){
            
//             // space
//             for(int s = 1; s <= r  ; s++){
//                 System.out.print("  ");
//             }

//             // Star
//             for(int c = 1; c <= 2 * (n-r)-1 ; c++){
//                 System.out.print(" *");
//             }

//             System.out.println();


//         }
//     }
// }
/*  ################################################################## 

Q: holo Piramid Pattern

      * 
    *   * 
  *       *
*           *
  *       *
    *   * 
      * 
      

*/

// class Pattern{
//     public static void main(String args[]){
//         int n = 4; 

//         // Upper half, including the middle row
//         for(int r = 1; r <= n; r++){
            
//             // space
//             for(int s = 1; s <= n - r ; s++){
//                 System.out.print("  ");
//             }

//             // Star
//             for(int c = 1; c <= r; c++){
//                 if(c == 1 || c == r  ){
//                     System.out.print("*   ");
//                 }
//                  else {
//                     System.out.print("    ");
//                 }
//             }
//             System.out.println();


//         }

//         // Lower half
//         for(int r = 1; r < n; r++){
            
//             // space
//             for(int s = 1; s <= r  ; s++){
//                 System.out.print("  ");
//             }

//             // Star
//             for(int c = 1; c <= n-r ; c++){
//                 if(c == 1 || c == n -r){
//                     System.out.print("*   ");
//                 }
//                  else {
//                     System.out.print("    ");
//                 }
//             }

//             System.out.println();


//         }
//     }
// }




/*  ################################################################## 

// Q: Solid  Pattern

// *             *
// * *         * *
// * * *     * * *
// * * * * * * * *
// * * * * * * * *
// * * *     * * * 
// * *         * * 
// *             *

// */

// class Pattern {
//     public static void main(String[] args) {
//         int n = 4;

//         // Upper half
//         for (int r = 1; r <= n; r++) {

//             // Division 1: Upper-left stars
//             for (int c = 1; c <= r; c++) {
//                 System.out.print("* ");
//             }

//             // Middle gap: 2 spaces per empty position
//             for (int s = 1; s <= 2 * (n - r); s++) {
//                 System.out.print("  ");
//             }

//             // Division 2: Upper-right stars
//             for (int c = 1; c <= r; c++) {
//                 System.out.print("* ");
//             }

//             // Move to next line
//             System.out.println();
//         }

//         // Lower half
//         for (int r = n; r >= 1; r--) {

//             // Division 3: Lower-left stars
//             for (int c = 1; c <= r; c++) {
//                 System.out.print("* ");
//             }

//             // Middle gap: 2 spaces per empty position
//             for (int s = 1; s <= 2 * (n - r); s++) {
//                 System.out.print("  ");
//             }

//             // Division 4: Lower-right stars
//             for (int c = 1; c <= r; c++) {
//                 System.out.print("* ");
//             }

//             // Move to next line
//             System.out.println();
//         }
//     }
// }




/*  ################################################################## 
Q: Solid  Pattern

* * * * * * *
  * * * * * 
    * * *
      * 
    * * *
  * * * * *
* * * * * * * 

*/

// class Pattern {
//     public static void main(String[] args) {
//         int n = 4;

//         // Upper half: inverted pyramid, including the middle row
//         for (int r = 1; r <= n; r++) {
//             // Print leading spaces
//             for (int s = 1; s <= r - 1; s++) {
//                 System.out.print("  ");
//             }

//             // Print 7, 5, 3, then 1 star
//             for (int c = 1; c <= 2 * (n - r) + 1; c++) {
//                 System.out.print(" *");
//             }

//             System.out.println();
//         }

//         // Lower half: start at r = 2 to skip the middle row
//         for (int r = 2; r <= n; r++) {
//             // Print leading spaces
//             for (int s = 1; s <= n - r; s++) {
//                 System.out.print("  ");
//             }

//             // Print 3, 5, then 7 stars
//             for (int c = 1; c <= 2 * r - 1; c++) {
//                 System.out.print(" *");
//             }

//             System.out.println();
//         }
//     }
// }




/*  ################################################################## 
Q: Solid  Pattern

1
1 2
1 2 3
1 2 3 4 
1 2 3 4 5

*/

// class Pattern{
//   public static void main(String args[]){
//     int n = 5;

//     for(int r = 1; r <= n; r++){
//       for(int c = 1; c <= r; c++){
//         System.out.print(c +" ");
//       }
//       System.out.println();

//     }
//   }
// }

// /*  ################################################################## 
// Q: Solid  Pattern

// 1
// 2  3
// 4  5  6
// 7  8  9  10
// 11 12 13 14 15

// */

// class Pattern{
//   public static void main(String args[]){
//     int n = 5;
//     int count = 1;

//     for(int r = 1; r <= n; r++){
//       for(int c = 1; c <= r; c++){
//         System.out.print(count+ " ");
//         count++;
//       }
//       System.out.println();

//     }
//   }
// }


// /*  ################################################################## 
// Q: Solid  Pattern

// A
// A B 
// A B C
// A B C D
// A B C D E


// */

// class Pattern{
//   public static void main(String args[]){
//     int n = 5;
//     int count = 1;

//     for(int r = 1; r <= n; r++){
//       for(int c = 1; c <= r; c++){
//         char ans = (char) ('A' + c - 1);
//         System.out.print(ans + " ");
//       }
//       System.out.println();

//     }
//   }
// }


// /*  ################################################################## 
// Q: Solid  Pattern

// E
// E D
// E D C
// E D C B
// E D C B A

// */

// class Pattern{
//   public static void main(String args[]){
//     int n = 5;
//     int count = 1;

//     for(int r = 1; r <= n; r++){
//       for(int c = 1; c <= r; c++){
//         char ans = (char) ('A' + n - c);
//         System.out.print(ans + " ");
//       }
//       System.out.println();

//     }
//   }
// }


/*  ################################################################## 
Q: Solid  Pattern

            1
          1 2 1
        1 2 3 2 1
      1 2 3 4 3 2 1       



*/

// class Pattern {
//     public static void main(String[] args) {
//         int n = 4;

//         for (int r = 1; r <= n; r++) {
//             // Print spaces before the numbers
//             for (int s = 1; s <= n - r; s++) {
//                 System.out.print("  ");
//             }

//             // Print 2 * r - 1 numbers in each row
//             for (int c = 1; c <= 2 * r - 1; c++) {
//                 if (c <= r) {
//                     // Increase from 1 to r
//                     System.out.print(c + " ");
//                 } else {
//                     // Decrease from r - 1 to 1
//                     System.out.print((2 * r - c) + " ");
//                 }
//             }

//             // Move to the next row
//             System.out.println();
//         }
//     }
// }


/*  ################################################################## 
Q: Solid  Pattern

            1
          2 2 2
        3 3 3 3 3
      4 4 4 4 4 4 4    



*/

// class Pattern {
//     public static void main(String[] args) {
//         int n = 4;

//         for (int r = 1; r <= n; r++) {
//             // Print spaces before the numbers
//             for (int s = 1; s <= n - r; s++) {
//                 System.out.print("  ");
//             }

//             // Print the row number 2 * r - 1 times
//             for (int c = 1; c <= 2 * r - 1; c++) {
//                 System.out.print(r + " ");
//             }

//             // Move to the next row
//             System.out.println();
//         }
//     }
// }


/*  ################################################################## 
Q: Solid  Pattern

            A
          A B A
        A B C B A
      A B C D C B A       



*/

// class Pattern {
//     public static void main(String[] args) {
//         int n = 4;

//         for (int r = 1; r <= n; r++) {
//             // Print spaces before the letters
//             for (int s = 1; s <= n - r; s++) {
//                 System.out.print("  ");
//             }

//             // Print 2 * r - 1 letters in each row
//             for (int c = 1; c <= 2 * r - 1; c++) {
//                 if (c <= r) {
//                     // Print letters in ascending order
//                     char letter = (char) ('A' + c - 1);
//                     System.out.print(letter + " ");
//                 } else {
//                     // Print letters in descending order
//                     char letter = (char) ('A' + (2 * r - c) - 1);
//                     System.out.print(letter + " ");
//                 }
//             }

//             // Move to the next row
//             System.out.println();
//         }
//     }
// }