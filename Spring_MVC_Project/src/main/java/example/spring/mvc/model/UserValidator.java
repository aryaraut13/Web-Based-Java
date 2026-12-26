package example.spring.mvc.model;

public class UserValidator {
	public static boolean isValid(User currentUser) {
		boolean success = false;
		String currentUid = currentUser.getUserName();
		String currentPwd = currentUser.getPassword();
		if(
				"admin".equals(currentUid) 
				&& 
				"asAdmin".equals(currentPwd)
		)
		success = true;
		return success;
	}

}
