import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MapApp {
    static Scanner userinput = new Scanner(System.in);
    public static void main(String[] args) {

        //Create map to hold the usernames and passwords.
        Map<String,String> passwords = new HashMap<>();

        //Add the usernames and passwords.
        passwords.put("ljcruxton", "135792");
        passwords.put("hmbaxter", "hmb89745");
        passwords.put("llsmith", "kkk25689");
        passwords.put("eijohnson", "lskjf65484");
        passwords.put("adlskdjfs", "ies445891");

        //Create another map to hold the messages.
        Map<String,String> messages = new HashMap<>();

        //Add the messages into the list.
        messages.put("ljcruxton", "Hey Luke, I sent you an email earlier.");
        messages.put("hmbaxter", "Could I borrow some sugar from you?");
        messages.put("llsmith", "Lucy, would you like to come over for dinner?");
        messages.put("eijohnson", "Your package will be delivered tommorow.");
        messages.put("adlskdjfs", "I found your keys at school yesterday.");

        //Test to see if an exception is thrown in this code. I looked up the try catch statments online so that I can display a custom message if the user enters an incorrect username.
        try {

            //Have the user enter their username.
            System.out.print("Enter your username --> ");
            String username = userinput.nextLine();

            //Have the user enter their password.
            System.out.print("Enter your password --> ");
            String userPassword = userinput.nextLine();
            
            //Test if the password that the user entered is the one corresponding to the username that they entered.
            if (passwords.get(username).equals(userPassword)){
                
                //If it is, then print out the message that corresponds to that username.
                System.out.println(messages.get(username));
            }
            
            //Test if the password entered by the user does not correspond to the username they entered.
            else if (!passwords.get(username).equals(userPassword)){

                //If they don't correspond, tell the user that the password they entered was incorrect.
                System.out.println("The password you entered was incorrect.");
        }
        //If the Null Pointer Exception is thrown the code inside this statement will run.
        } catch (NullPointerException e) {
            //If the exception is thrown, tell the user that they entered an incorrect username.
            System.out.println("The username you entered was incorrect.");
        }
    }
    
}