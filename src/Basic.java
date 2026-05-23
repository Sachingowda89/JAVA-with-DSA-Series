import java.util.Scanner;

public class Basic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

/*
    //if else-if statements

        if (age == 18) {
            System.out.println("the age is exact ADULT");
        } else if (age>=18) {
            System.out.println("the age is more adults age person");
        } else {
            System.out.println("the age is childesh");
        }

 /*

// switch statements
     System.out.println("enter the which month  want ");
        int months= sc.nextInt();
        switch (months){
            case 1:
                System.out.println("jan");
            break;
            case 2:
                System.out.println("feb");
                break;
            case 3:
                System.out.println("march");
                break;
            case 4:
                System.out.println("april");
                break;
            case 5:
                System.out.println("may");
                break;
            case 6:
                System.out.println("june");
                break;

            case 7:
                System.out.println("julay");
                break;
            default:
                System.out.println("the months is invalid");
        }
        */

        /*

   System.out.println("which day you want");
     int day=sc.nextInt();
     switch (day){
         case 1:
             System.out.println("monday");
             break;
         case 2:
             System.out.println("tuesday");
             break;
         default:
             System.out.println("there no day input feisd we mention");
     }

*/

//        nested-if else statement
/*
        int age =19;
        String name="male";
        if(name=="male"){
            System.out.println("you sare the male ");
            if(age>=18){
               System.out.println("the age is greter than 18 and ") ;
            }
            else {
                System.out.println("the age is lesst than 18");
            }
        }
        else{
            System.out.println("you are a not male ");
            if(age<=18){
                System.out.println("the age is less than 18 and ") ;
            }
            else {
                System.out.println("the age is not lesst than 18");
            }
        }
*/

//        if -else-ef  statement
/*
        int accuracy=40;
        if(accuracy>=70){
            System.out.println("the accuracy excelent ");
        }
        else if(accuracy>=50){
            System.out.println("the accuracy is good");
        } else if (accuracy>=30) {
            System.out.println(" accuracy is average");
        }
        else {
            System.out.println("need improvement");
        }

 */
//    ternary operator

    int number =44;
    String name=(number>50?"yes":"no");
      System.out.println(name);


    }
}
