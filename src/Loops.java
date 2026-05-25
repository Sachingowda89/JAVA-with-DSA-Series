
public class Loops {
 public  static  void main(String[] args){
    /*
     for(int i=1;i<=50; i+=2){
         System.out.println("the i number is ="+i);
         System.out.println();
     }

     */
     // react angle diagrama
     /*
     for(int i=1;i<=5; i++){
         for (int j=1;j<=5;j++){
             System.out.println("*");
         }
         System.out.println(" ");
     }
    */
// break statement: nearest loop to exit completerly not got another iteration
/*
     for(int k=1;k<10;k++){
         if(k==5){
             break;
         }
     System.out.println("the number is "+k);
     }
*/
     //continue statenment  : skip the that paritculer condition then print all the remaing number
     /*
     for(int k=1;k<10;k++){
         if(k==5||k==9){
             continue;
         }
         System.out.println("the number is "+k);
     }
*/
     // while loop statement
     /*
     int i=1;
     while(i<=3){
        int j=1;
        while (j<=3){
            System.out.println(" the i value is ="+i +" the j value is ="+j);
            j++;
        }
        i++;
     }

      */

     // do while loop statement
     /*
     int i=1;
     do{
         System.out.println(i);
         i++;
     }
     while (i<=5);

      */
// reverse the last digit
     /*
     int n=1967;
     int rev=0;
     while(n>0){
         int lastdiit=n%10;
         System.out.println("the last figit is =" + lastdiit);
         rev=(rev*10)+lastdiit;
         n=n/10;
     }
   System.out.println(rev);

      */
     /*  using for loop
     int n=6729;
     int rev=0;
     for(; n>0; n=n/10){
        int lastdigit=n%10;
        System.out.println("the last digit is"+lastdigit);
        rev=(rev*10)+lastdigit;
     }
     System.out.println(rev);

      */
// using string builder
     /*
     String var="sachin";
     StringBuilder sb=new StringBuilder(String.valueOf(var));
     System.out.println(sb.reverse());

      */

 }
}
