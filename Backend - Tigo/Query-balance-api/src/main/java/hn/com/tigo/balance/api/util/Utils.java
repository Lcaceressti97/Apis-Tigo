package hn.com.tigo.balance.api.util;

public class Utils {

	public static String getMessageCause(Exception e) {
		return e.getCause() != null ? e.getCause().getMessage() : e.getMessage();
	}

}
