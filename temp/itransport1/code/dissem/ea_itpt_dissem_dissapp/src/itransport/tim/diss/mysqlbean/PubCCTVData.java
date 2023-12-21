package itransport.tim.diss.mysqlbean;

import java.sql.Timestamp;

public class PubCCTVData{
	private String ID;
	private String RD_NAME;
	private Double PUB_X;
	private Double PUB_Y;
	private Double ITPT_X;
	private Double ITPT_Y;
	private Double DIST;
	private Double LAT;
	private Double LON;
	private String URL_SOURCE;
	private String URL_BIG;
	private String URL_SMALL;
	private byte[] IMG;
	private byte[] IMG_SMALL;
	private Timestamp PUB_DATE;
	private Timestamp RETRIEVAL_DATE;
	public PubCCTVData() {
		super();
	}
	public PubCCTVData(String iD, String rD_NAME, Double pUB_X, Double pUB_Y,
			Double iTPT_X, Double iTPT_Y, Double dIST, Double lAT, Double lON,
			String uRL_SOURCE, String uRL_BIG, String uRL_SMALL, byte[] iMG,
			byte[] iMG_SMALL, Timestamp pUB_DATE, Timestamp rETRIEVAL_DATE) {
		super();
		ID = iD;
		RD_NAME = rD_NAME;
		PUB_X = pUB_X;
		PUB_Y = pUB_Y;
		ITPT_X = iTPT_X;
		ITPT_Y = iTPT_Y;
		DIST = dIST;
		LAT = lAT;
		LON = lON;
		URL_SOURCE = uRL_SOURCE;
		URL_BIG = uRL_BIG;
		URL_SMALL = uRL_SMALL;
		IMG = iMG;
		IMG_SMALL = iMG_SMALL;
		PUB_DATE = pUB_DATE;
		RETRIEVAL_DATE = rETRIEVAL_DATE;
	}
	public String getID() {
		return ID;
	}
	public void setID(String iD) {
		ID = iD;
	}
	public String getRD_NAME() {
		return RD_NAME;
	}
	public void setRD_NAME(String rD_NAME) {
		RD_NAME = rD_NAME;
	}
	public Double getPUB_X() {
		return PUB_X;
	}
	public void setPUB_X(Double pUB_X) {
		PUB_X = pUB_X;
	}
	public Double getPUB_Y() {
		return PUB_Y;
	}
	public void setPUB_Y(Double pUB_Y) {
		PUB_Y = pUB_Y;
	}
	public Double getITPT_X() {
		return ITPT_X;
	}
	public void setITPT_X(Double iTPT_X) {
		ITPT_X = iTPT_X;
	}
	public Double getITPT_Y() {
		return ITPT_Y;
	}
	public void setITPT_Y(Double iTPT_Y) {
		ITPT_Y = iTPT_Y;
	}
	public Double getDIST() {
		return DIST;
	}
	public void setDIST(Double dIST) {
		DIST = dIST;
	}
	public Double getLAT() {
		return LAT;
	}
	public void setLAT(Double lAT) {
		LAT = lAT;
	}
	public Double getLON() {
		return LON;
	}
	public void setLON(Double lON) {
		LON = lON;
	}
	public String getURL_SOURCE() {
		return URL_SOURCE;
	}
	public void setURL_SOURCE(String uRL_SOURCE) {
		URL_SOURCE = uRL_SOURCE;
	}
	public String getURL_BIG() {
		return URL_BIG;
	}
	public void setURL_BIG(String uRL_BIG) {
		URL_BIG = uRL_BIG;
	}
	public String getURL_SMALL() {
		return URL_SMALL;
	}
	public void setURL_SMALL(String uRL_SMALL) {
		URL_SMALL = uRL_SMALL;
	}
	public byte[] getIMG() {
		return IMG;
	}
	public void setIMG(byte[] iMG) {
		IMG = iMG;
	}
	public byte[] getIMG_SMALL() {
		return IMG_SMALL;
	}
	public void setIMG_SMALL(byte[] iMG_SMALL) {
		IMG_SMALL = iMG_SMALL;
	}
	public Timestamp getPUB_DATE() {
		return PUB_DATE;
	}
	public void setPUB_DATE(Timestamp pUB_DATE) {
		PUB_DATE = pUB_DATE;
	}
	public Timestamp getRETRIEVAL_DATE() {
		return RETRIEVAL_DATE;
	}
	public void setRETRIEVAL_DATE(Timestamp rETRIEVAL_DATE) {
		RETRIEVAL_DATE = rETRIEVAL_DATE;
	}
	@Override
	public String toString() {
		return "PubCCTVData [ID=" + ID + ", RD_NAME=" + RD_NAME + ", PUB_X="
				+ PUB_X + ", PUB_Y=" + PUB_Y + ", ITPT_X=" + ITPT_X
				+ ", ITPT_Y=" + ITPT_Y + ", DIST=" + DIST + ", LAT=" + LAT
				+ ", LON=" + LON + ", URL_SOURCE=" + URL_SOURCE + ", URL_BIG="
				+ URL_BIG + ", URL_SMALL=" + URL_SMALL + ", PUB_DATE="
				+ PUB_DATE + ", RETRIEVAL_DATE=" + RETRIEVAL_DATE + "]";
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((ID == null) ? 0 : ID.hashCode());
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		PubCCTVData other = (PubCCTVData) obj;
		if (ID == null) {
			if (other.ID != null)
				return false;
		} else if (!ID.equals(other.ID))
			return false;
		return true;
	}
}
