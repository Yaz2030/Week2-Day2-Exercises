import java.util.Scanner;

public class Exercises {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        //Q1
        System.out.print("Pls Enter a first integer: ");
        int num1 = sc.nextInt();
        System.out.print("Pls Enter a second integer: ");
        int num2 = sc.nextInt();
        System.out.print("Pls Enter a third integer: ");
        int num3 = sc.nextInt();

        int smalest = findSmalestNum(num1, num2 ,num3);
        System.out.println("The smalest number is: "+ smalest);


        //Q2
        System.out.print("Please enter a number: ");
        int inputNum = sc.nextInt();
        System.out.print("The number is: " + checkNumberSign(inputNum) );

        //Q3
        System.out.println("Password rule:\n 1. A password must have at least eight characters.\n2. A password consists of onlu letters and digits.\n3. A password must contain at least two digit.");
        System.out.println("Input a password (You are agreeing to the above terms and conditions): ");

        String password = sc.nextLine();


        while(!checkPasswordRules(password)){
            System.out.println("Password is invalid: " + password);
            System.out.println("Check the rules and try again: ");
            password = sc.nextLine();
        }


        System.out.println("Password is valid: " + password);

    }

    //Q1
    public static int findSmalestNum(int num1, int num2, int num3){
        if (num1 <= num2 && num1 <= num3){
            return num1;
        } else if (num2 <= num1 && num2 <= num3) {
            return num2;
        }else {
            return num3;
        }
    }


    //Q2
    public static String checkNumberSign(int inputNum){
        if (inputNum > 0){
            return "Positive";
        }else if (inputNum < 0){
            return "Negative";
        }else {
            return "Zero";
        }
    }

    //Q3
    public static Boolean checkPasswordRules(String password){
        int countDigit = 0;
        for (int i = 0; i < password.length(); i++){
            if (Character.isDigit(password.charAt(i))){

                countDigit++;
            }
            if (!Character.isLetterOrDigit(password.charAt(i))){
                return false;
            }
        }

        if (password.length() >= 8 && countDigit >= 2 ){
            return true;
        }else {
            return false;
        }
    }




}
