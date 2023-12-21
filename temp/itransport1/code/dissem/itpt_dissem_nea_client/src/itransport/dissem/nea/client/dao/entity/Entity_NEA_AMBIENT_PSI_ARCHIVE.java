package itransport.dissem.nea.client.dao.entity;

import java.util.Date;

import itransport.dao.annotation.Column;
import itransport.dao.annotation.Table;

@Table(TableName = "NEA_AMBIENT_PSI_ARCHIVE")
public class Entity_NEA_AMBIENT_PSI_ARCHIVE {

	@Column(ColumnName = "RECORD_DATETIME", PrimaryKey = true)
	protected Date RECORD_DATETIME;

	@Column(ColumnName = "ID", PrimaryKey = true)
	protected String ID;

	@Column(ColumnName = "NAME")
	protected String NAME;

	@Column(ColumnName = "STATUS")
	protected String STATUS;

	@Column(ColumnName = "LATITUDE")
	protected Float LATITUDE;

	@Column(ColumnName = "LONGITUDE")
	protected Float LONGITUDE;

	@Column(ColumnName = "NPSI")
	protected Float NPSI;

	@Column(ColumnName = "NPSI_CO")
	protected Float NPSI_CO;

	@Column(ColumnName = "NPSI_SO2")
	protected Float NPSI_SO2;

	@Column(ColumnName = "NPSI_NO2")
	protected Float NPSI_NO2;

	@Column(ColumnName = "NPSI_O3")
	protected Float NPSI_O3;

	@Column(ColumnName = "NPSI_PM10")
	protected Float NPSI_PM10;

	@Column(ColumnName = "NPSI_PM25")
	protected Float NPSI_PM25;

	@Column(ColumnName = "NPSI_PM25_3HR")
	protected Float NPSI_PM25_3HR;

	@Column(ColumnName = "NO2_1HR_MAX")
	protected Float NO2_1HR_MAX;

	@Column(ColumnName = "NO2_1HR_MAX_UNIT")
	protected String NO2_1HR_MAX_UNIT;

	@Column(ColumnName = "O3_8HR_MAX")
	protected Float O3_8HR_MAX;

	@Column(ColumnName = "O3_8HR_MAX_UNIT")
	protected String O3_8HR_MAX_UNIT;

	@Column(ColumnName = "SO2_24HR")
	protected Float SO2_24HR;

	@Column(ColumnName = "SO2_24HR_UNIT")
	protected String SO2_24HR_UNIT;

	@Column(ColumnName = "PM25_24HR")
	protected Float PM25_24HR;

	@Column(ColumnName = "PM25_24HR_UNIT")
	protected String PM25_24HR_UNIT;

	@Column(ColumnName = "PM10_24HR")
	protected Float PM10_24HR;

	@Column(ColumnName = "PM10_24HR_UNIT")
	protected String PM10_24HR_UNIT;

	@Column(ColumnName = "CO_8HR_MAX")
	protected Float CO_8HR_MAX;

	@Column(ColumnName = "CO_8HR_MAX_UNIT")
	protected String CO_8HR_MAX_UNIT;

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
	public Float getNPSI() {
		return NPSI;
	}
	public void setNPSI(Float nPSI) {
		NPSI = nPSI;
	}
	public Float getNPSI_CO() {
		return NPSI_CO;
	}
	public void setNPSI_CO(Float nPSI_CO) {
		NPSI_CO = nPSI_CO;
	}
	public Float getNPSI_SO2() {
		return NPSI_SO2;
	}
	public void setNPSI_SO2(Float nPSI_SO2) {
		NPSI_SO2 = nPSI_SO2;
	}
	public Float getNPSI_NO2() {
		return NPSI_NO2;
	}
	public void setNPSI_NO2(Float nPSI_NO2) {
		NPSI_NO2 = nPSI_NO2;
	}
	public Float getNPSI_O3() {
		return NPSI_O3;
	}
	public void setNPSI_O3(Float nPSI_O3) {
		NPSI_O3 = nPSI_O3;
	}
	public Float getNPSI_PM10() {
		return NPSI_PM10;
	}
	public void setNPSI_PM10(Float nPSI_PM10) {
		NPSI_PM10 = nPSI_PM10;
	}
	public Float getNPSI_PM25() {
		return NPSI_PM25;
	}
	public void setNPSI_PM25(Float nPSI_PM25) {
		NPSI_PM25 = nPSI_PM25;
	}
	public Float getNPSI_PM25_3HR() {
		return NPSI_PM25_3HR;
	}
	public void setNPSI_PM25_3HR(Float nPSI_PM25_3HR) {
		NPSI_PM25_3HR = nPSI_PM25_3HR;
	}
	public Float getNO2_1HR_MAX() {
		return NO2_1HR_MAX;
	}
	public void setNO2_1HR_MAX(Float nO2_1HR_MAX) {
		NO2_1HR_MAX = nO2_1HR_MAX;
	}
	public String getNO2_1HR_MAX_UNIT() {
		return NO2_1HR_MAX_UNIT;
	}
	public void setNO2_1HR_MAX_UNIT(String nO2_1HR_MAX_UNIT) {
		NO2_1HR_MAX_UNIT = nO2_1HR_MAX_UNIT;
	}
	public Float getO3_8HR_MAX() {
		return O3_8HR_MAX;
	}
	public void setO3_8HR_MAX(Float o3_8hr_MAX) {
		O3_8HR_MAX = o3_8hr_MAX;
	}
	public String getO3_8HR_MAX_UNIT() {
		return O3_8HR_MAX_UNIT;
	}
	public void setO3_8HR_MAX_UNIT(String o3_8hr_MAX_UNIT) {
		O3_8HR_MAX_UNIT = o3_8hr_MAX_UNIT;
	}
	public Float getSO2_24HR() {
		return SO2_24HR;
	}
	public void setSO2_24HR(Float sO2_24HR) {
		SO2_24HR = sO2_24HR;
	}
	public String getSO2_24HR_UNIT() {
		return SO2_24HR_UNIT;
	}
	public void setSO2_24HR_UNIT(String sO2_24HR_UNIT) {
		SO2_24HR_UNIT = sO2_24HR_UNIT;
	}
	public Float getPM25_24HR() {
		return PM25_24HR;
	}
	public void setPM25_24HR(Float pM25_24HR) {
		PM25_24HR = pM25_24HR;
	}
	public String getPM25_24HR_UNIT() {
		return PM25_24HR_UNIT;
	}
	public void setPM25_24HR_UNIT(String pM25_24HR_UNIT) {
		PM25_24HR_UNIT = pM25_24HR_UNIT;
	}
	public Float getPM10_24HR() {
		return PM10_24HR;
	}
	public void setPM10_24HR(Float pM10_24HR) {
		PM10_24HR = pM10_24HR;
	}
	public String getPM10_24HR_UNIT() {
		return PM10_24HR_UNIT;
	}
	public void setPM10_24HR_UNIT(String pM10_24HR_UNIT) {
		PM10_24HR_UNIT = pM10_24HR_UNIT;
	}
	public Float getCO_8HR_MAX() {
		return CO_8HR_MAX;
	}
	public void setCO_8HR_MAX(Float cO_8HR_MAX) {
		CO_8HR_MAX = cO_8HR_MAX;
	}
	public String getCO_8HR_MAX_UNIT() {
		return CO_8HR_MAX_UNIT;
	}
	public void setCO_8HR_MAX_UNIT(String cO_8HR_MAX_UNIT) {
		CO_8HR_MAX_UNIT = cO_8HR_MAX_UNIT;
	}
	@Override
	public String toString() {
		return "Entity_NEA_AMBIENT_PSI [RECORD_DATETIME=" + RECORD_DATETIME
				+ ", ID=" + ID + ", NAME=" + NAME + ", STATUS=" + STATUS
				+ ", LATITUDE=" + LATITUDE + ", LONGITUDE=" + LONGITUDE
				+ ", NPSI=" + NPSI + ", NPSI_CO=" + NPSI_CO + ", NPSI_SO2="
				+ NPSI_SO2 + ", NPSI_NO2=" + NPSI_NO2 + ", NPSI_O3=" + NPSI_O3
				+ ", NPSI_PM10=" + NPSI_PM10 + ", NPSI_PM25=" + NPSI_PM25
				+ ", NPSI_PM25_3HR=" + NPSI_PM25_3HR + ", NO2_1HR_MAX="
				+ NO2_1HR_MAX + ", NO2_1HR_MAX_UNIT=" + NO2_1HR_MAX_UNIT
				+ ", O3_8HR_MAX=" + O3_8HR_MAX + ", O3_8HR_MAX_UNIT="
				+ O3_8HR_MAX_UNIT + ", SO2_24HR=" + SO2_24HR
				+ ", SO2_24HR_UNIT=" + SO2_24HR_UNIT + ", PM25_24HR="
				+ PM25_24HR + ", PM25_24HR_UNIT=" + PM25_24HR_UNIT
				+ ", PM10_24HR=" + PM10_24HR + ", PM10_24HR_UNIT="
				+ PM10_24HR_UNIT + ", CO_8HR_MAX=" + CO_8HR_MAX
				+ ", CO_8HR_MAX_UNIT=" + CO_8HR_MAX_UNIT + "]";
	}
}
