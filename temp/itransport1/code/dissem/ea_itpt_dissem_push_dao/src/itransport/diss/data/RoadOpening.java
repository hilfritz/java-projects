package itransport.diss.data;

import java.sql.Date;

public class RoadOpening {
	private static final String	RO_TEL_NBR_KEY			= "applcnt_tel_nbr=";
	private static final int	RO_TEL_NBR_KEY_LENGTH	= RO_TEL_NBR_KEY.length();
	private static final String	PR_TEL_NBR_KEY			= "cont_tel_nbr=";
	private static final int	PR_TEL_NBR_KEY_LENGTH	= PR_TEL_NBR_KEY.length();
	private static final String	TEL_NRB_PREFIX			= "For details, please call ";
	private static final Date	ZERO_DATE				= new Date(0L);

	private String				id;
	private String				type;
	private Date				startDate;
	private Date				endDate;
	private String				svcDeptName;
	private String				roadname;
	private String				laneClosure;
	private String				other;

	public RoadOpening() {
	}

	public RoadOpening(	String id,
						String type,
						Date startDate,
						Date endDate,
						String svcDeptName,
						String roadname,
						String laneClosure,
						String other) {
		this.id = id;
		this.type = type;
		this.startDate = startDate;
		this.endDate = endDate;
		this.svcDeptName = svcDeptName;
		this.roadname = roadname;
		this.laneClosure = laneClosure;
		this.other = other;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getStartDate() {
		if (startDate == null || startDate.equals(ZERO_DATE))
			return "";
		else
			return startDate.toString();
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		if (endDate == null || endDate.equals(ZERO_DATE))
			return "";
		else
			return endDate.toString();
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getSvcDeptName() {
		return svcDeptName;
	}

	public void setSvcDeptName(String svcDeptName) {
		this.svcDeptName = svcDeptName;
	}

	public String getRoadname() {
		return roadname;
	}

	public void setRoadname(String roadname) {
		this.roadname = roadname;
	}

	public String getLaneClosure() {
		return laneClosure;
	}

	public void setLaneClosure(String laneClosure) {
		this.laneClosure = laneClosure;
	}

	public String getOther() {
		return other;
	}

	public void setOther(String other) {
		this.other = other;
	}

	/*
	 * This method tries to extract Tel_nbr number from other variable for Road
	 * Opening
	 */
	public String getRoTelNbr() {
		int startIndex = other.indexOf(RO_TEL_NBR_KEY);

		// If found
		if (startIndex != -1) {

			// This will get the starting index of the number
			startIndex += RO_TEL_NBR_KEY_LENGTH;
			int endIndex = other.indexOf("|", startIndex);

			// If able to locate the end of the number
			if (endIndex != -1) {
				return TEL_NRB_PREFIX + other.substring(startIndex, endIndex);
			}
		}

		// If cannot find, return -
		return "-";
	}

	/*
	 * This method tries to extract Tel_nbr number from other variable for
	 * Planned Road Opening
	 */
	public String getPRTelNbr() {
		int startIndex = other.indexOf(PR_TEL_NBR_KEY);

		// If found
		if (startIndex != -1) {

			// This will get the starting index of the number
			startIndex += PR_TEL_NBR_KEY_LENGTH;
			int endIndex = other.indexOf("|", startIndex);

			// If able to locate the end of the number
			if (endIndex != -1) {
				return TEL_NRB_PREFIX + other.substring(startIndex, endIndex);
			}
		}

		// If cannot find, return -
		return "-";
	}
}
