
package com.vti.backend.ultis;

import java.util.regex.Pattern;


/**
 * 
 */
public class Validator {
	private static final Pattern EMAIL = Pattern.compile(
            "^[A-Za-z0-9]+@(?:[A-Za-z0-9](?:[A-Za-z0-9-]*[A-Za-z0-9])?\\.)+[A-Za-z0-9]{2,}$"
    );

	public static boolean isValidEmail(String email) {
        if (email == null) return false;
        if (email.contains("_")) return false;
        return EMAIL.matcher(email).matches();
    }

   
}
