

import java.util.Date;

public class testDate {

	public static void main (String[] args)
	{
		Date date = new Date();
		Long time = 1301366768557L;
		date.setTime(time);
		System.out.println(date);
	}
}
