package itransport.oim.intf.erp;

/**
 * <p>Title: </p>
 * <p>Description: This class is used to check MAPPING_UPDATE table every mid-night
 * at 00:00:00 to see if there is need to reload mapping table.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import itransport.utils.DB_Connection;
import itransport.utils.DB_Connection.CONN;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

import org.apache.log4j.Logger;

public class MappingUpdateThread
{
	private static Logger log = Logger.getLogger(MappingUpdateThread.class);

	private Timer _timer;

//	public static void main(String[] argv)
//	{
//		Calendar cal = Calendar.getInstance();
//		long curr = cal.getTime().getTime();
//		cal.add(Calendar.DAY_OF_MONTH,1);
//		cal.set(Calendar.HOUR_OF_DAY,0);
//		cal.set(Calendar.MINUTE,0);
//		cal.set(Calendar.SECOND,0);
//		long next = cal.getTime().getTime();
//		int delay = (int)(next - curr);
//		new MappingUpdateThread().startTimer(delay);
//	}

	public void TiHubMappingUpdateThread()
	{
	}

	public void startTimer(int delay)
	{
		_timer = new Timer();
		//set the interval to one day
		_timer.schedule(new updateMappingJob(),delay,1*24*60*60*1000);
		//timer_.schedule(new updateMappingJob(),delay,5*60*1000);
	}

	class updateMappingJob extends TimerTask
	{
		public updateMappingJob()
		{
		}

		public void run()
		{
			updateMapping();
		}

		private void updateMapping()
		{
			String query= "select TABLE_NAME from dbo.MAPPING_UPDATE where TABLE_NAME='ERP_LINK_MAPPING' and UPDATE_DATE>?";
			ResultSet rs = null;
			PreparedStatement ps = null;
			Connection conn = null;
			boolean flag = false;

			try
			{
				log.info("MappingUpdate thread started at "+new Date().toString()); //added by Wang Dongyun on 22/04/2005
				//System.out.println("MappingUpdate thread started at "+new Date().toString());
				Calendar cal = Calendar.getInstance();
				cal.set(Calendar.DAY_OF_MONTH,-1);   
				conn = DB_Connection.getConnection(CONN.OPE, false);
				//check landmark table
				ps = conn.prepareStatement(query);
				ps.setTimestamp(1,new Timestamp(cal.getTime().getTime()));
				rs = ps.executeQuery();
				if (rs.next())
				{//changed jeye link mapping table
					log.info("ERP_LINK_MAPPING changed"); //added by Wang Dongyun on 22/04/2005
					//System.out.println("ERP_LINK_MAPPING changed");
					flag = true;
				}
				DB_Connection.close(rs);
				DB_Connection.close(ps);
				DB_Connection.close(conn);
				if (flag)
				{
					ERPInterface.createHashtable();
				}
			}
			catch(SQLException se1)
			{
				log.error("MappingUpdateThread.updateMapping: "+se1.toString());
				//System.out.println(se1.getMessage());
			}
			catch (Exception e)
			{
				log.error("MappingUpdateThread.updateMapping "+e.toString());
				//e.printStackTrace();
			}
			finally
			{
				DB_Connection.close(rs);
				DB_Connection.close(ps);
				DB_Connection.close(conn);
			}
		}
	}
}