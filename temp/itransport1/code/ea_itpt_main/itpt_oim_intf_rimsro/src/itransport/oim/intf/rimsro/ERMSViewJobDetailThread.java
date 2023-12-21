package itransport.oim.intf.rimsro;

import itransport.structViewjobdetail;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;


import org.apache.log4j.Logger;

public class ERMSViewJobDetailThread implements Runnable {

	private static Logger log = Logger
			.getLogger(ERMSViewJobDetailThread.class);
	private static final int CONST_MAX_CONNECTION_TRY = 30;
	private static final int CONST_CONNECTION_FAIL_SLEEP_INTERVAL = 1 * 1000;

	private DB_Handler _viewjobdetail_db_agent;

	// Try Max 30 times , 1 second each.
	// This setting because there will be a new thread created every 1 minute,
	// and we dont want to have multiple object requesting at one time.

	/**
	 * Start a new View Job Detail Retrieving Thread for eRMS.
	 * 
	 * @param viewjobdetail_db_agent
	 *            Created by Caller, but closed by ERMSViewJobDetailThread
	 *            class.
	 */
	private ERMSViewJobDetailThread( DB_Handler viewjobdetail_db_agent) 
	{
		this.set_viewjobdetail_db_agent(viewjobdetail_db_agent);
	}

	/**
	 * Start a new View Job Detail Retrieving Thread for RIMSRO.
	 * (*eRMS ViewJobDetailThread object creation of is handled by this
	 * function.)
	 * 
	 * @param viewjobdetail_db_agent
	 *            Created by Caller, but closed by ERMSViewJobDetailThread
	 *            class.
	 */
	public static void start(DB_Handler viewjobdetail_db_agent) 
	{
		new Thread( new ERMSViewJobDetailThread(viewjobdetail_db_agent) ).start();
	}

	public void set_viewjobdetail_db_agent(	DB_Handler viewjobdetail_db_agent) 
	{
		this._viewjobdetail_db_agent = viewjobdetail_db_agent;
	}

	@Override
	public void run() 
	{
		log.info("Started eRMS View Job Detail Retrival Process...");
		
		// Ensure DB Connection can be established and establish it...
		boolean DBConnectionSecured = ensureDBConnection(this._viewjobdetail_db_agent);
		if (!DBConnectionSecured) {
			log.info("Connection cannot secured! End ERMSViewJobDetailThread thread...");
			return;
		}

		try {
			structViewjobdetail[] viewJobDetails = getViewJobDetails();
			
			log.info("View Job Details - Sending "+viewJobDetails.length+" records to OIE.");
			RIMSROInterface._intf.ERMS_View_Job_Details(viewJobDetails);
		} catch (Exception e) {
			log.error(
					"ERMSViewJobDetailThread Error while retrieving information from DB.",
					e);
		} finally {
			this._viewjobdetail_db_agent.disconnt();
		}

		log.info("Ended View Job Detail Retrival Process...");
	}

	private structViewjobdetail[] getViewJobDetails() throws SQLException 
	{
		
		List<structViewjobdetail> viewjobdetails = new ArrayList<structViewjobdetail>();
		

		ResultSet rs;
		String strQuery = 
				"SELECT " +
					"VIEW_JOB_DETL.JOB_NUM 					AS JOB_NUM, " +
					"VIEW_JOB_DETL.PWAS_APP_REF_NUM 		AS PWAS_APP_REF_NUM, " +
					"VIEW_JOB_DETL.APP_ID_NUM 				AS APP_ID_NUM, " +
					"VIEW_JOB_DETL.APP_DT 					AS APP_DT, " +
					"VIEW_JOB_DETL.APP_ST_CD 				AS APP_ST_CD, " +
					"VIEW_JOB_DETL.APP_ST_CD_DESC 			AS APP_ST_CD_DESC, " +
					"VIEW_JOB_DETL.UPD_DTTM 				AS UPD_DTTM, " +
					"VIEW_JOB_DETL.PBLIC_USR_NAM			AS PBLIC_USR_NAM, " +
					"VIEW_JOB_DETL.BIZ_TEL_NUM 				AS BIZ_TEL_NUM, " +
					"VIEW_JOB_DETL.BIZ_HP_NUM 				AS BIZ_HP_NUM, " +
					"VIEW_JOB_DETL.EMAIL_ADDR_TXT 			AS EMAIL_ADDR_TXT, " +
					"VIEW_JOB_DETL.SVC_DEPT_NAM 			AS SVC_DEPT_NAM, " +
					"VIEW_JOB_DETL.NUM_RD_CNT				AS NUM_RD_CNT, " +
					"VIEW_JOB_DETL.UTLTY_LGTH_CNT 			AS UTLTY_LGTH_CNT, " +
					"VIEW_JOB_DETL.CNTRT_NAM  				AS CNTRT_NAM, " +
					"VIEW_JOB_DETL.FIRM_NAM 				AS FIRM_NAM, " +
					"VIEW_JOB_DETL.CNTRT_EMAIL_ADDR_TXT 	AS CNTRT_EMAIL_ADDR_TXT, " +
					"VIEW_JOB_DETL.SUP_NUM 					AS SUP_NUM, " +
					"VIEW_JOB_DETL.SUP_NAM 					AS SUP_NAM, " +
					"VIEW_JOB_DETL.SUP_TEL_NUM 				AS SUP_TEL_NUM, " +
					"VIEW_JOB_DETL.SUP_HP_NUM 				AS SUP_HP_NUM, " +
					"VIEW_JOB_DETL.EST_CMNCE_DT				AS EST_CMNCE_DT, " +
					"VIEW_JOB_DETL.EST_CMPL_DT				AS EST_CMPL_DT, " +
					"VIEW_JOB_DETL.APPR_EST_CMNCE_DT		AS APPR_EST_CMNCE_DT, " +
					"VIEW_JOB_DETL.APPR_EST_CMPL_DT 		AS APPR_EST_CMPL_DT, " +
					"VIEW_JOB_DETL.ACTL_CMNCE_DT 			AS ACTL_CMNCE_DT, " +
					"VIEW_JOB_DETL.ACTL_CMPL_DT				AS ACTL_CMPL_DT, " +
					"VIEW_JOB_DETL.ATT_NUM 					AS ATT_NUM, " +
					"VIEW_JOB_DETL.FILE_NAM 				AS FILE_NAM " +
				"FROM VIEW_JOB_DETL "+
				"ORDER BY " +
					"VIEW_JOB_DETL.JOB_NUM";
		log.info(strQuery);

		rs = this._viewjobdetail_db_agent
				.execWithStatementRelease(strQuery);
		while (rs.next()) {
			try {
				String job_num 				= resetNullString(rs.getString("JOB_NUM"));
				String pwas_app_ref_num 	= resetNullString(rs.getString("PWAS_APP_REF_NUM"));
				String app_id_num			= resetNullString(rs.getString("APP_ID_NUM"));
				long app_dt	 				= getWithDefaultTimestamp(rs.getTimestamp("APP_DT")).getTime();
				String app_st_cd 			= resetNullString(rs.getString("APP_ST_CD"));
				String app_st_cd_desc		= resetNullString(rs.getString("APP_ST_CD_DESC"));
				long upd_dttm				= getWithDefaultTimestamp(rs.getTimestamp("UPD_DTTM")).getTime();
				String pblic_usr_nam		= resetNullString(rs.getString("PBLIC_USR_NAM"));
				String biz_tel_num			= resetNullString(rs.getString("BIZ_TEL_NUM"));
				String biz_hp_num			= resetNullString(rs.getString("BIZ_HP_NUM"));
				String email_addr_txt		= resetNullString(rs.getString("EMAIL_ADDR_TXT"));
				String svc_dept_nam			= resetNullString(rs.getString("SVC_DEPT_NAM"));
				int num_rd_cnt		 		= rs.getInt("NUM_RD_CNT");
				int utlty_lgth_cnt			= rs.getInt("UTLTY_LGTH_CNT");
				String cntrt_nam			= resetNullString(rs.getString("CNTRT_NAM"));
				String firm_nam 			= resetNullString(rs.getString("FIRM_NAM"));
				String cntrt_email_addr_txt	= resetNullString(rs.getString("CNTRT_EMAIL_ADDR_TXT"));
				int sup_num					= rs.getInt("SUP_NUM");
				String sup_nam		 		= resetNullString(rs.getString("SUP_NAM"));
				String sup_tel_num	 		= resetNullString(rs.getString("SUP_TEL_NUM"));
				String sup_hp_num			= resetNullString(rs.getString("SUP_HP_NUM"));
				long est_cmnce_dt			= getWithDefaultTimestamp(rs.getTimestamp("EST_CMNCE_DT")).getTime();
				long est_cmpl_dt			= getWithDefaultTimestamp(rs.getTimestamp("EST_CMPL_DT")).getTime();
				long appr_est_cmnce_dt		= getWithDefaultTimestamp(rs.getTimestamp("APPR_EST_CMNCE_DT")).getTime();
				long appr_est_cmpl_dt		= getWithDefaultTimestamp(rs.getTimestamp("APPR_EST_CMPL_DT")).getTime();
				long actl_cmnce_dt			= getWithDefaultTimestamp(rs.getTimestamp("ACTL_CMNCE_DT")).getTime();
				long actl_cmpl_dt			= getWithDefaultTimestamp(rs.getTimestamp("ACTL_CMPL_DT")).getTime();				
				int att_num					= rs.getInt("ATT_NUM");
				String file_nam				= resetNullString(rs.getString("FILE_NAM"));
				
				structViewjobdetail objViewJobDetail = new structViewjobdetail();
				
				
				objViewJobDetail.job_num 		= job_num;
				objViewJobDetail.pwas_app_ref_num 		= pwas_app_ref_num;
				objViewJobDetail.app_id_num 		= app_id_num;
				objViewJobDetail.app_dt 	= app_dt;
				objViewJobDetail.app_st_cd 		= app_st_cd;
				objViewJobDetail.app_st_cd_desc 	= app_st_cd_desc;
				objViewJobDetail.upd_dttm 	= upd_dttm;
				objViewJobDetail.pblic_usr_nam 		= pblic_usr_nam;
				objViewJobDetail.biz_tel_num 		= biz_tel_num;
				objViewJobDetail.biz_hp_num 	= biz_hp_num;
				objViewJobDetail.email_addr_txt 	= email_addr_txt;
				objViewJobDetail.svc_dept_nam 	= svc_dept_nam;
				objViewJobDetail.num_rd_cnt 		= num_rd_cnt;
				objViewJobDetail.utlty_lgth_cnt 	= utlty_lgth_cnt;
				objViewJobDetail.cntrt_nam 		= cntrt_nam;
				objViewJobDetail.firm_nam 		= firm_nam;
				objViewJobDetail.cntrt_email_addr_txt 		= cntrt_email_addr_txt;
				objViewJobDetail.sup_num 		= sup_num;
				objViewJobDetail.sup_nam 		= sup_nam;
				objViewJobDetail.sup_tel_num 		= sup_tel_num;
				objViewJobDetail.sup_hp_num 		= sup_hp_num;
				objViewJobDetail.est_cmnce_dt 		= est_cmnce_dt;
				objViewJobDetail.est_cmpl_dt 		= est_cmpl_dt;
				objViewJobDetail.appr_est_cmnce_dt 		= appr_est_cmnce_dt;
				objViewJobDetail.appr_est_cmpl_dt 		= appr_est_cmpl_dt;
				objViewJobDetail.actl_cmnce_dt 		= actl_cmnce_dt;
				objViewJobDetail.actl_cmpl_dt 		= actl_cmpl_dt;
				objViewJobDetail.att_num 		= att_num;
				objViewJobDetail.file_nam 		= file_nam;
				
				viewjobdetails.add(objViewJobDetail);
				

			} catch (SQLException e) {
				log.error("Error while retrieving information from SQL ResultSet.");
			}
		}

		log.info("View Job Details - Retrieved "+viewjobdetails.size()+" records from DB.");
				
		return viewjobdetails.toArray(new structViewjobdetail[0]);
	}

	private boolean ensureDBConnection(DB_Handler db_agent) {
		for (int i = 1; i <= CONST_MAX_CONNECTION_TRY; i++) {
			try {
				// Return if the connection is established.
				if (db_agent.connect()) {
					return true;
				}
				log.info("Fail DB Connection: " + i + " Times.");
			} catch (Exception e) {
				log.error(
						"ERMSViewJobDetailThread DB Connection Establish Error:  ",
						e);
			}

			// Sleep if it doesn't connect
			try {
				Thread.sleep(CONST_CONNECTION_FAIL_SLEEP_INTERVAL);
			} catch (InterruptedException e) {
				log.error("ERMSViewJobDetailThread Retry Wait Error: ", e);
			}
		}

		return false;
	}
	
	private Timestamp getWithDefaultTimestamp(Timestamp ts){
		if(ts==null){
			ts = new Timestamp(0);
		}
		return ts;
	}
	
	private String resetNullString(String str){
		return resetNullString(str, "");
	}
	
	private String resetNullString(String str, String defaultValue){
		if(str==null){
			str = defaultValue;
		}
		return str;
	}
}
