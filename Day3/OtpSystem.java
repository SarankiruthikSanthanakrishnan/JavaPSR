package Day3;

import java.util.Scanner;

class Auth{
    private String password="123456";

    public boolean authenticate(String password){
        if(this.password.equals(password)){
            return true;
        }
        else{
            return false;
        }
    }

    public String generateOtp(){
        int otp = (int) Math.floor(Math.random() * 1000000);
        return String.format("%06d",otp);
    }

    public boolean validateOtp(String otp,String enteredOtp){
        if(otp.equals(enteredOtp)){
            return true;
        }
        else{
            return false;
        }
    }
}

public class OtpSystem {
    public static void main(String[] args){
        Auth auth = new Auth();
        String password,userOtp;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your Password : ");
        password = sc.nextLine();
        if(auth.authenticate(password.trim()))
        {
            String otp = auth.generateOtp();
            System.out.println("The OTP is "+otp);
            System.out.print("Enter the OTP : ");
            userOtp = sc.nextLine();
            if(auth.validateOtp(otp,userOtp.trim())){
                System.out.print("Logged In Successfully ");
            }
            else{
                System.out.print("Otp is Invalid");
            }
        }
        else{
            System.out.print("Password is Invalid");
        }
        sc.close();
    }
}
