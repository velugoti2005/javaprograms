package customexceptions;


public class PasswordValidation {
	public static void passwordLength(String s) throws InvalidPasswordException
	{
		if(s.length()<8)
		{
			throw new InvalidPasswordException("password must contain atleast 8 characters");
		}
		System.out.println("Password created Successfully");
	}
   public static void main(String[] args)  {
	   try {
	passwordLength("hella");
	   }catch(InvalidPasswordException ae)
	   {
		   System.out.println(ae.getMessage());
	   }
	   System.out.println("program Finished");
}
}
  class InvalidPasswordException extends Exception {
	
	public InvalidPasswordException(String string) {
		super(string);
	}

}

