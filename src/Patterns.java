public class Patterns {
    public  static void main(String[] args){

        // inverted -star pattern
        /*
****
***
**
*

        int n=4;
        for(int i=1;i<=n;i++){
            for(int str=1;str<=n-i+1;str++){
                System.out.print("*");

            }
            System.out.println();
        }

         */

        //Half - pyramid
        /*
1
12
123
1234
        int n=4 ;
        for(int i=1;i<=4;i++){
            for(int j=1; j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
   */
// react angle
   /*
****
****
****
****
        int n=4;
        for (int i=1;i<=n;i++){
            for (int j=1;j<=n;j++){
              System.out.print("*");
            }
            System.out.println();
        }

         */
        /*
1
22
333                                                      java Patterns.java
1234
        int n=4;
        for(int i=1;i<=n;i++){
           for(int j=1;j<=i;j++){
               System.out.print(i);
           }
           System.out.println(" ");
        }
   */
        /*
1
12
123
1234
12345
123456
        int n=6;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println(" ");
        }

         */

        /*
12345
1234
123
12
1
        int n=5;
        for (int i=1;i<=n;i++){
            for(int j=1; j<=n-i+1;j++){
                System.out.print(j);
            }
            System.out.println();
        }
 */
        /*
        pattern is
      *
     ***
    *****
   *******
  *********


        int n=4;
        for(int i=0;i<=n;i++){
            //space
            for(int j=0;j<=n-i+1;j++){
                System.out.print(" ");
            }
            //star
            for(int j=0;j<2*i+1;j++){
                System.out.print("*");
            }

            //space
            for(int j=0;j<=n-i+1;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
   */
     /*
***************
 *************
  ***********
   *********
    *******
     *****
      ***
       *

     int n=7;
     for (int i=0;i<=n;i++){
         //space
         for (int j=0;j<i;j++){
             System.out.print(" ");
         }
         //Star
         for (int j=0;j<2*n-(2*i-1);j++){
             System.out.print("*");
         }
         //Space
         for (int j=0;j<i;j++){
             System.out.print(" ");
         }
      System.out.println();
     }
       *

      */
        /*
           *
          ***
         *****
        *******
       *********
       *********
        *******
         *****
          ***
           *


        int n=4;
        for(int i=0;i<=n;i++){
            //space
            for(int j=0;j<n-i+1;j++){
                System.out.print(" ");
            }
            //star
            for(int j=0;j<2*i+1;j++){
                System.out.print("*");
            }

            //space
            for(int j=0;j<n-i+1;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
        for (int i=0;i<=n;i++){
            //space
            for (int j=0;j<=i;j++){
                System.out.print(" ");
            }
            //Star
            for (int j=0;j<2*n-(2*i-1);j++){
                System.out.print("*");
            }
            //Space
            for (int j=0;j<=i;j++){
                System.out.print(" ");
            }
            System.out.println();
        }

         */

        /*

         *
         **
         ***
         ****
         *****
         ****
         ***
         **
         *


        int n=5;
        for(int i=1;i<=2*n-1;i++){
            int star=i;
            if(i>n){
               star=2*n-i;
            }
            for(int j=1;j<=star;j++){
                System.out.print("*");
            }
            System.out.println();
        }
         */

        /*
1
01
101
0101
10101

       int n=5;
       int start=1;

       for(int i=0;i<n;i++){
           if(i%2==0) {
               start = 1;
           }
           else {
               start=0;
           }
           for(int j=0;j<=i;j++){
               System.out.print(start);
               start=1-start;
           }

           System.out.println();
       }
         */
        /*

        1      1
        12    21
        123  321
        12344321


        int n=5;
        int space=6;
        for(int i=1;i<n;i++) {
            // number
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            //space
            for (int j = 1; j <=space; j++) {
                System.out.print(" ");
            }
            //number
            for (int j = i; j >=1; j--) {
                System.out.print(j);
            }
            space-=2;
            System.out.println();
        }


         */
        /*
        1
        23
        456
        78910
        1112131415


        int n=5;
        int start=1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(start);
                start+=1;
            }
            System.out.println();
        }

         */
        /*
A
AB
ABC
ABCD
ABCDE

        int n=5;
        for(int i=1;i<=n;i++){
            for(char ch='A';ch<'A'+i;ch++){
                System.out.print(ch);
            }
            System.out.println();
        }

         */
        /*
ABCDE
ABCD
ABC
AB
A

        int n=5;
        for(int i=1;i<=n;i++){
            for(char ch='A';ch<'A'+(n-i+1);ch++){
                System.out.print(ch);
            }
            System.out.println();
        }
*/
/*
A
BB
CCC
DDDD
EEEEE

        int n=5;
        for(int i=0;i<n;i++){
            char ch=(char)('A'+i);
            for(int j=0;j<=i;j++){
                System.out.print(ch);

            }
            System.out.println();
        }


 */

        /*
**********
****  ****
***    ***
**      **
*        *
*        *
**      **
***    ***
****  ****
**********

        int n=5;
        int intialSpace=0;
        for(int i=0;i<n;i++){

            // star
            for(int j=0; j<n-i;j++){
                System.out.print("*");
            }
            // space
            for(int j=0;j<intialSpace;j++ ){
                System.out.print(" ");
            }
            for(int j=0; j<n-i;j++){
                System.out.print("*");
            }
            intialSpace+=2;
            System.out.println();
        }
       int inspace=8;
        for(int i=0; i<n;i++){
            //star
             for (int j=0; j<=i;j++){
                 System.out.print("*");
             }
             //space
            for(int j=0;j<inspace;j++){
                System.out.print(" ");
            }
            //star
            for (int j=0; j<=i;j++){
                System.out.print("*");
            }
            inspace-=2;
            System.out.println();
        }
*/
        /*
E
DE
CDE
BCDE
ABCDE
        int n=5;
        for(int i=0;i<n;i++){
            // char
            for(char ch= (char)('E' - i); ch<='E'; ch++){
                System.out.print(ch);
            }
            System.out.println();
        }
  */
/*
 *        *
 **      **
 ***    ***
 ****  ****
 **********
 ****  ****
 ***    ***
 **      **
 *        *

      int n=5;
      int inspace=2*n-2;
      for(int i=1;i<=2*n-1;i++){
          //for Star
          int star=i;
          if(i>n){
           star= 2*n-i;
          }
        //star
          for(int j=1;j<=star;j++){
              System.out.print("*");
          }
          //space
          for (int j=1;j<=inspace;j++){
              System.out.print(" ");
          }
          //star
          for(int j=1;j<=star;j++){
              System.out.print("*");
          }
          if(i<n){
              inspace-=2;
          }
          else{
              inspace+=2;
          }

          System.out.println();
      }
 */
        /*
 *****
 *   *
 *   *
 *   *
 *****

        int n=5;
        for(int i=0;i<n;i++){
            //star
            for (int j=0;j<n;j++){
                if(i==0||j==0||i==n-1 ||j==n-1){
                    System.out.print("*");
                }
                //space
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

         */


    }
}
