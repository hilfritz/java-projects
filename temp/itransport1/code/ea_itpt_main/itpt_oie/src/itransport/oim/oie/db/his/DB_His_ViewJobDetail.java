package itransport.oim.oie.db.his;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.Calendar;

import org.apache.log4j.Logger;

import itransport.structViewjobdetail;
import itransport.utils.DB_Connection;

public class DB_His_ViewJobDetail {
	private static Logger log = Logger.getLogger(DB_His_ViewJobDetail.class);

	// Insert all records
	public static void insertViewJobDetails(structViewjobdetail[] jobs) throws Exception {
		log.debug("Insert records into dbo.HIST_VIEW_JOB_DETL start");
		if (jobs == null) {
			throw new IllegalArgumentException();
		}

		for (int i = 0; i < jobs.length; i++) {
			insertViewJobDetail(jobs[i]);
		}
		log.debug("Insert records into dbo.HIST_VIEW_JOB_DETL end");
	}

	// Insert individual record
	public static void insertViewJobDetail(structViewjobdetail job) throws Exception {
		if (job == null) {
			throw new IllegalArgumentException();
		}

		// Get current Date to time stamp the retrieval time.
		long retrievalDate = Calendar.getInstance().getTimeInMillis();

		PreparedStatement pstmt = null;
		Connection conn = null;
		try {
			String strQuery = "Insert into dbo.HIST_VIEW_JOB_DETL (" + "JOB_NUM," // Job ID
					+ "PWAS_APP_REF_NUM," // LTA-Prompt Application / Notification Number
					+ "APP_ID_NUM," // Application Number
					+ "APP_DT," // Application Date
					+ "APP_ST_CD," // Application Status Code
					+ "APP_ST_CD_DESC," // Application Status Description
					+ "UPD_DTTM," // Updated Date and Time
					+ "PBLIC_USR_NAM," // Name
					+ "BIZ_TEL_NUM," // Telephone Number
					+ "BIZ_HP_NUM," // Hand Phone Number
					+ "EMAIL_ADDR_TXT," // Email Address
					+ "SVC_DEPT_NAM," // Department/Firm
					+ "NUM_RD_CNT," // Total Number of Roads
					+ "UTLTY_LGTH_CNT," // Utility Length (m)
					+ "CNTRT_NAM," // Contractor Name
					+ "FIRM_NAM," // Contractor company
					+ "CNTRT_EMAIL_ADDR_TXT," // Contractor Email Address
					+ "SUP_NUM," // Supervisor Number
					+ "SUP_NAM," // Supervisor Name
					+ "SUP_TEL_NUM," // Supervisor Telephone No
					+ "SUP_HP_NUM," // Supervisor Hand phone No
					+ "EST_CMNCE_DT," // Estimated commencement Date
					+ "EST_CMPL_DT," // Estimated Completion Date
					+ "APPR_EST_CMNCE_DT," // Approved commencement date
					+ "APPR_EST_CMPL_DT," // Approved completion date
					+ "ACTL_CMNCE_DT," // Actual commencement date
					+ "ACTL_CMPL_DT," // Actual completion date
					+ "ATT_NUM," // Attachment Number
					+ "FILE_NAM," // Attachment file name
					+ "RETRIVL_DT" // Retrieval Date
					+ ") values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

			boolean autoCommit = true;
			conn = DB_Connection.getHistoryConnection(autoCommit);
			pstmt = conn.prepareStatement(strQuery);

			int i = 1;
			pstmt.setString(i++, job.job_num);
			pstmt.setString(i++, job.pwas_app_ref_num);
			pstmt.setString(i++, job.app_id_num);
			pstmt.setTimestamp(i++, new Timestamp(job.app_dt));
			pstmt.setString(i++, job.app_st_cd);
			pstmt.setString(i++, job.app_st_cd_desc);
			pstmt.setTimestamp(i++, new Timestamp(job.upd_dttm));
			pstmt.setString(i++, job.pblic_usr_nam);
			pstmt.setString(i++, job.biz_tel_num);
			pstmt.setString(i++, job.biz_hp_num);
			pstmt.setString(i++, job.email_addr_txt);
			pstmt.setString(i++, job.svc_dept_nam);
			pstmt.setInt(i++, job.num_rd_cnt);
			pstmt.setInt(i++, job.utlty_lgth_cnt);
			pstmt.setString(i++, job.cntrt_nam);
			pstmt.setString(i++, job.firm_nam);
			pstmt.setString(i++, job.cntrt_email_addr_txt);
			pstmt.setInt(i++, job.sup_num);
			pstmt.setString(i++, job.sup_nam);
			pstmt.setString(i++, job.sup_tel_num);
			pstmt.setString(i++, job.sup_hp_num);
			pstmt.setTimestamp(i++, new Timestamp(job.est_cmnce_dt));
			pstmt.setTimestamp(i++, new Timestamp(job.est_cmpl_dt));
			pstmt.setTimestamp(i++, new Timestamp(job.appr_est_cmnce_dt));
			pstmt.setTimestamp(i++, new Timestamp(job.appr_est_cmpl_dt));
			pstmt.setTimestamp(i++, new Timestamp(job.actl_cmnce_dt));
			pstmt.setTimestamp(i++, new Timestamp(job.actl_cmpl_dt));
			pstmt.setInt(i++, job.att_num);
			pstmt.setString(i++, job.file_nam);
			pstmt.setTimestamp(i++, new Timestamp(retrievalDate));

			pstmt.executeUpdate();

		} catch (Exception ex) {
			log.error("Error when inserting View Job Details record into DB. JOB_NUM:" + job.job_num);
			throw ex;
		} finally {
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}
}
