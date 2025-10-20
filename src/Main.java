import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        //Exercise one
        System.out.println("1- Please enter three numbers to check which one is the smallest ");
        System.out.println("Please enter first number: ");
        int num1E1 = input.nextInt();
        System.out.println("Please enter second number: ");
        int num2E1 = input.nextInt();
        System.out.println("Please enter third number: ");
        int num3E1 = input.nextInt();
        findSmallest(num1E1,num2E1,num3E1);

        // Exercise two
        System.out.println("2- Please enter a number to check if it negative or positive or zero. ");
        int num1E2 = input.nextInt();
        checkNumber(num1E2);
        input.nextLine();

        // Exercise three
        System.out.println("3- Please enter a password. password roles:\nA password must have at least ten characters. \nA password consists of only letters and digits. \nA password must contain at least two digits. ");
        String passWord = input.nextLine();
        if(onlyLettersDigits(passWord)==false||checkPasswordLength(passWord)==false||countNumbers(passWord)<2){
            System.out.printf("this paas word invalid: "+passWord);
        }else {
            System.out.printf("this paas word valid: "+passWord);
              }

    }//main
    /* 1 - Write a Java method to find the smallest number among three
    numbers. */
    public static void findSmallest (int num1 ,int num2 , int num3){
        if(num1>num2 && num1>num3){
            System.out.println("the smallest number is: "+num1);
        }else if (num2>num1 && num2>num3) {
            System.out.println("the smallest number is: "+num2);
        }else{
            System.out.println("the smallest number is: "+num3);
        }
    }//findSmallest

/*2 - Write a Java method that check if the entered number is negative or
positive or zero. */

public static void checkNumber (int num1 ){
    if(num1<0) {
        System.out.println(num1+" this number negative");
    }else if(num1==0){
        System.out.println(num1+" this number zero");
    }else{
        System.out.println(num1+" this number positive");

    }
}//checkNumber

/* 3 - Write a Java method to check whether a string is a valid password. */
public static boolean checkPasswordLength(String password ){
    boolean isValid = true ;
    if(password.length()<10){
        isValid=false;
    }
    return isValid;
}
    public static int countNumbers (String password ){
    int count =0;
    for(char c : password.toCharArray()){
        if(Character.isDigit(c)){
            count++;
        }
    }
    return count;
    }

    public static boolean onlyLettersDigits (String password ){
        for(char c : password.toCharArray()){
            if(!Character.isDigit(c)&&!Character.isAlphabetic(c)){
                return false;
            }
        }return true;
    }

}//main class