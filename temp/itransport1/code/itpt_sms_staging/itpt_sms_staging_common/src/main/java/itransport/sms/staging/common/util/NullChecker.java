package itransport.sms.staging.common.util;

public class NullChecker {
	public static boolean isAnyNull(Object... objects){
		for(Object object : objects){
			if(object == null){
				return true;
			}
		}
		return false;
	}
}
