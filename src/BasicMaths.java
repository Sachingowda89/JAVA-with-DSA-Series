public class BasicMaths {
    public static  void main(String[] args){
        /*
      //extrationg the digits //reverse the digit //count the ditgit
        int n=7392;
        int rev=0;
       int  count=0;
      while(n>0){
       int lastDigit=n%10;
       System.out.println("the last digit is "+lastDigit);
       count+=1;
       rev=rev*10+lastDigit;
       n=n/10;
      }
      System.out.println("the reverse of the number: "+ rev);
      System.out.println("the count of the number: "+ count);


         */
        //number is palindrome or not
       /*
        int n=1221;
        int duplicate=n;
        int rev=0;
        while(n>0){
            int lastDigit=n%10;
            rev=rev*10+lastDigit;
            n=n/10;
        }
        if(duplicate==rev){
            System.out.println("the number is palindrome : " + rev);
        }
        else {
            System.out.println("the number is not palindrom : "+rev);
        }

        */
        /*
        //check the number is prime number or not
        int n=17;
        int count=0;
        for(int i=1;i<=n;i++){
            if(n%i==0){
               count++;
               System.out.println(i);
            }
        }
        if(count==2){
            System.out.println("the number is prime ");
        }
        else{
            System.out.println("number is not prime number");
        }

         */
        //check the number is astroniming number or not
        /*
        int n=371;
        int duplicate=n;
        int sum=0;
      int lastdigit;
        while(n>0){
             lastdigit=n%10;
             sum=(sum+lastdigit*lastdigit*lastdigit);
           n=n/10;
        }
        if(sum==duplicate){
            System.out.println("the num is astronoming number"+sum);
        }
        else {
            System.out.println("the num is not a astronoming number");
        }

         */


        //GCD  or HCF
 /*
        int n1=9,n2=12;
        int GCD=1;
        for(int i=1;i<=n1;i++){
            if(n1%i==0 && n2%i==0){
                 GCD=i;
            }
        }
        System.out.println(GCD);
  */
/* or
        int n1=10,n2=20;
        for(int i=Math.min(n1,n2);i>=1;i--){
            if(n1%i==0 && n2%i==0){
                System.out.println(i);
                break;
            }
        }
 */

    }
}
