package itransport.tim.diss.mysqlbean;

import java.util.Date;

public class NEAWeatherData {
	protected Date RECORD_DATETIME;
	protected String ID;
	protected String NAME;
	protected String STATUS;
	protected Float LATITUDE;
	protected Float LONGITUDE;
	protected Float DBT_1M_F;
	protected String DBT_1M_F_UNIT;
	protected Float TB1_RAINFALL_5MIN_TOTAL_F;
	protected String TB1_RAINFALL_5MIN_TOTAL_F_UNIT;
	protected Float TB1_RAINFALL_30MIN_TOTAL_F;
	protected String TB1_RAINFALL_30MIN_TOTAL_F_UNIT;
	protected Float TB1_RAINFALL_1HR_TOTAL_F;
	protected String TB1_RAINFALL_1HR_TOTAL_F_UNIT;

	public Date getRECORD_DATETIME() {
		return RECORD_DATETIME;
	}

	public void setRECORD_DATETIME(Date rECORD_DATETIME) {
		RECORD_DATETIME = rECORD_DATETIME;
	}

	public String getID() {
		return ID;
	}

	public void setID(String iD) {
		ID = iD;
	}

	public String getNAME() {
		return NAME;
	}

	public void setNAME(String nAME) {
		NAME = nAME;
	}

	public String getSTATUS() {
		return STATUS;
	}

	public void setSTATUS(String sTATUS) {
		STATUS = sTATUS;
	}

	public Float getLATITUDE() {
		return LATITUDE;
	}

	public void setLATITUDE(Float lATITUDE) {
		LATITUDE = lATITUDE;
	}

	public Float getLONGITUDE() {
		return LONGITUDE;
	}

	public void setLONGITUDE(Float lONGITUDE) {
		LONGITUDE = lONGITUDE;
	}

	public Float getDBT_1M_F() {
		return DBT_1M_F;
	}

	public void setDBT_1M_F(Float dBT_1M_F) {
		DBT_1M_F = dBT_1M_F;
	}

	public String getDBT_1M_F_UNIT() {
		return DBT_1M_F_UNIT;
	}

	public void setDBT_1M_F_UNIT(String dBT_1M_F_UNIT) {
		DBT_1M_F_UNIT = dBT_1M_F_UNIT;
	}

	public Float getTB1_RAINFALL_5MIN_TOTAL_F() {
		return TB1_RAINFALL_5MIN_TOTAL_F;
	}

	public void setTB1_RAINFALL_5MIN_TOTAL_F(Float tB1_RAINFALL_5MIN_TOTAL_F) {
		TB1_RAINFALL_5MIN_TOTAL_F = tB1_RAINFALL_5MIN_TOTAL_F;
	}

	public String getTB1_RAINFALL_5MIN_TOTAL_F_UNIT() {
		return TB1_RAINFALL_5MIN_TOTAL_F_UNIT;
	}

	public void setTB1_RAINFALL_5MIN_TOTAL_F_UNIT(
			String tB1_RAINFALL_5MIN_TOTAL_F_UNIT) {
		TB1_RAINFALL_5MIN_TOTAL_F_UNIT = tB1_RAINFALL_5MIN_TOTAL_F_UNIT;
	}

	public Float getTB1_RAINFALL_30MIN_TOTAL_F() {
		return TB1_RAINFALL_30MIN_TOTAL_F;
	}

	public void setTB1_RAINFALL_30MIN_TOTAL_F(Float tB1_RAINFALL_30MIN_TOTAL_F) {
		TB1_RAINFALL_30MIN_TOTAL_F = tB1_RAINFALL_30MIN_TOTAL_F;
	}

	public String getTB1_RAINFALL_30MIN_TOTAL_F_UNIT() {
		return TB1_RAINFALL_30MIN_TOTAL_F_UNIT;
	}

	public void setTB1_RAINFALL_30MIN_TOTAL_F_UNIT(
			String tB1_RAINFALL_30MIN_TOTAL_F_UNIT) {
		TB1_RAINFALL_30MIN_TOTAL_F_UNIT = tB1_RAINFALL_30MIN_TOTAL_F_UNIT;
	}

	public Float getTB1_RAINFALL_1HR_TOTAL_F() {
		return TB1_RAINFALL_1HR_TOTAL_F;
	}

	public void setTB1_RAINFALL_1HR_TOTAL_F(Float tB1_RAINFALL_1HR_TOTAL_F) {
		TB1_RAINFALL_1HR_TOTAL_F = tB1_RAINFALL_1HR_TOTAL_F;
	}

	public String getTB1_RAINFALL_1HR_TOTAL_F_UNIT() {
		return TB1_RAINFALL_1HR_TOTAL_F_UNIT;
	}

	public void setTB1_RAINFALL_1HR_TOTAL_F_UNIT(
			String tB1_RAINFALL_1HR_TOTAL_F_UNIT) {
		TB1_RAINFALL_1HR_TOTAL_F_UNIT = tB1_RAINFALL_1HR_TOTAL_F_UNIT;
	}

	@Override
	public String toString() {
		return "Entity_NEA_WEATHER_DATA [RECORD_DATETIME=" + RECORD_DATETIME
				+ ", ID=" + ID + ", NAME=" + NAME + ", STATUS=" + STATUS
				+ ", LATITUDE=" + LATITUDE + ", LONGITUDE=" + LONGITUDE
				+ ", DBT_1M_F=" + DBT_1M_F + ", DBT_1M_F_UNIT=" + DBT_1M_F_UNIT
				+ ", TB1_RAINFALL_5MIN_TOTAL_F=" + TB1_RAINFALL_5MIN_TOTAL_F
				+ ", TB1_RAINFALL_5MIN_TOTAL_F_UNIT="
				+ TB1_RAINFALL_5MIN_TOTAL_F_UNIT
				+ ", TB1_RAINFALL_30MIN_TOTAL_F=" + TB1_RAINFALL_30MIN_TOTAL_F
				+ ", TB1_RAINFALL_30MIN_TOTAL_F_UNIT="
				+ TB1_RAINFALL_30MIN_TOTAL_F_UNIT
				+ ", TB1_RAINFALL_1HR_TOTAL_F=" + TB1_RAINFALL_1HR_TOTAL_F
				+ ", TB1_RAINFALL_1HR_TOTAL_F_UNIT="
				+ TB1_RAINFALL_1HR_TOTAL_F_UNIT + "]";
	}

}
