package umh.dao.vo;

import java.util.Calendar;
import java.util.Date;

import umh.common.exception.DateFormatException;
import umh.common.util.DateUtil;

public class UserLoginVO extends BaseVO implements InterfaceVO
{
	private String username;
	private String password;
	private Date loginDateTime;
	
	public String getUsername() 
	{
		return username;
	}

	public void setUsername(String username) 
	{
		this.username = username;
	}

	public String getPassword() 
	{
		return password;
	}

	public void setPassword(String password) 
	{
		this.password = password;
	}

	public String getLoginDateTime() 
	{
		String currentDate = "";
		try
    	{
    		currentDate = DateUtil.toString(Calendar.getInstance().getTime(), DateUtil.DATETIME_FORMAT);
    	}
    	catch(DateFormatException de)
    	{
        }

    	return currentDate;
		//return loginDateTime;
	}

	public Date getLoginDateTimeOrig() 
	{
		return loginDateTime;
	}

	public void setLoginDateTime(Date loginDateTime) {
		this.loginDateTime = loginDateTime;
	}
	
}
