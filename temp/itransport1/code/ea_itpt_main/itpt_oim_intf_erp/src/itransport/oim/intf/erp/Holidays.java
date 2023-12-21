package itransport.oim.intf.erp;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies</p>
 * @author Wang Dongyun
 * @version 1.0
 */

import itransport.utils.DB_Connection;
import itransport.utils.DB_Connection.CONN;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.log4j.Logger;

public class Holidays 
{
	private static Logger log = Logger.getLogger(Holidays.class);

	public Holidays() 
	{
	}

	public static boolean isHoliday(long time)
	{
		boolean flag = false;
		ResultSet rs = null;
		Connection conn = null;
		PreparedStatement ps = null;
		String query = "select STR_DATE from dbo.HOLIDAY where STR_DATE=?";

		try 
		{
			String str = new SimpleDateFormat("yyyy.MM.dd").format(new Date(time));
			//System.out.println(str);
			conn = DB_Connection.getConnection(CONN.OPE, false);
			ps = conn.prepareStatement(query);
			ps.setString(1,str);
			rs = ps.executeQuery();
			if (rs.next())
			{
				flag = true;
			}
			else
			{
				flag = false;
			} 
		} 
		catch (Exception e )
		{
			log.error("Holiday.isHoliday "+e.toString());
			//e.printStackTrace();
		}
		finally
		{
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
		return flag;
	}
}