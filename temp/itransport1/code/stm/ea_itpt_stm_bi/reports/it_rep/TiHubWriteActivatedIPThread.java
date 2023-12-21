package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to store activated IP into the historical
 * database.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.Date;
import java.sql.Timestamp;
import java.sql.SQLException;
import java.sql.Connection;
import oracle.sql.STRUCT;
import oracle.sql.StructDescriptor;
import oracle.sql.ARRAY;
import oracle.sql.ArrayDescriptor;
import itransport.structIPCmd;

public class TiHubWriteActivatedIPThread implements Runnable
{
  private final static String insert_stmt = "INSERT INTO dbo.HIST_ACTIVATED_IP ("+
            "ir_id,ip_id,activated_date,activated_ip) VALUES (?,?,?,?)";
  private Thread thread_;
  private int irId_;
  private int ipId_;
  private long activatedDate_;
  private structIPCmd[] activatedIp_;

  public static void main(String[] argv)
  {
    structIPCmd[] temp = new structIPCmd[1];
    temp[0]=new structIPCmd(1,"em","ctl","eqt_1","testcommand","test","MA");
    new TiHubWriteActivatedIPThread(2,2,System.currentTimeMillis(),temp).start();
  }

  public TiHubWriteActivatedIPThread(int irId, int ipId, long activatedDate,structIPCmd[] activatedIp)
  {
    irId_ = irId;
    ipId_ = ipId;
    activatedDate_ = activatedDate;
    activatedIp_ = activatedIp;
  }

  /** starts this thread */
  public void start()
  {
    thread_ = new Thread(this);
    thread_.start();
  }

  /** write activated IP from OI Engine into the historical database */
  public void run()
  {
    PreparedStatement ps = null;
    Connection conn = null;
    StructDescriptor sdesc = null;
    ArrayDescriptor adesc = null;
    Object[][] ipAttr = null;
    STRUCT[] ip = null;

    try
    {
      conn = TiHubDBAccess.getHistConnection();
      ps = conn.prepareStatement(insert_stmt);
      //((oracle.jdbc.OraclePreparedStatement)ps).setExecuteBatch(traffic_.length);
      sdesc = StructDescriptor.createDescriptor("DBO.ACTIVATED_IP_OBJ",conn);
      adesc = ArrayDescriptor.createDescriptor("DBO.ACTIVATED_IP_TBL",conn);
      ipAttr = new Object[activatedIp_.length][6];
      ip = new STRUCT[activatedIp_.length];
      for (int i=0;i<activatedIp_.length;i++)
      {
        ipAttr[i][0] = new BigDecimal(activatedIp_[i].cmd_id);
        ipAttr[i][1] = activatedIp_[i].sys_id;
        ipAttr[i][2] = activatedIp_[i].eqt_ctrl_type;
        ipAttr[i][3] = activatedIp_[i].eqt_site_id;
        ipAttr[i][4] = activatedIp_[i].cmd_parameter_list;
        ipAttr[i][5] = activatedIp_[i].cmd_status;
        ip[i] = new STRUCT(sdesc,conn,ipAttr[i]);
      }
      ARRAY newArray = new ARRAY(adesc,conn,ip);
      ps.setInt(1, irId_);
      ps.setInt(2, ipId_);
      ps.setTimestamp(3, new Timestamp(activatedDate_));
      ps.setArray(4,newArray);
      ps.executeUpdate();
      conn.commit();
      //update GUI
      TiHubUserInterface.setInfoConTime(TiHubUserInterface.HISTDB, System.currentTimeMillis());
    }
    catch(SQLException se)
    {
      System.out.println(se.getMessage());
      try
      {
        conn.rollback();
      }
      catch(SQLException sse)
      {
        System.out.println(sse.getMessage());
      }
    }
    catch(Exception e)
    {
      e.printStackTrace();
    }
    finally
    {
      TiHubDBAccess.close(ps);
      TiHubDBAccess.close(conn);
      activatedIp_ = null;
      sdesc = null;
      adesc = null;
      ipAttr = null;
      ip = null;
      System.gc();
    }
  }
}