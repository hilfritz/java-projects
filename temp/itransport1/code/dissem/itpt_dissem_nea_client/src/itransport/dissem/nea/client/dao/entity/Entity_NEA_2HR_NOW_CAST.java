package itransport.dissem.nea.client.dao.entity;

import java.util.Date;

import itransport.dao.annotation.Column;
import itransport.dao.annotation.Column.ConstraintType;
import itransport.dao.annotation.Table;

@Table(TableName = "NEA_2HR_NOW_CAST")
public class Entity_NEA_2HR_NOW_CAST{
	
	@Column(ColumnName = "FORECAST_DATETIME", PrimaryKey = true)
	private Date FORECAST_DATETIME;
	
	@Column(ColumnName = "VALID_TIME", Constraint = ConstraintType.NOT_NULL)
	private String VALID_TIME;
	
	@Column(ColumnName = "LOCATION_NAME", Constraint = ConstraintType.NOT_NULL, PrimaryKey = true)
	private String LOCATION_NAME;
	
	@Column(ColumnName = "LOCATION_LAT", Constraint = ConstraintType.NOT_NULL, PrimaryKey = true)
	private Double LOCATION_LAT;
	
	@Column(ColumnName = "LOCATION_LON", Constraint = ConstraintType.NOT_NULL, PrimaryKey = true)
	private double LOCATION_LON;
	
	@Column(ColumnName = "FORECAST", Constraint = ConstraintType.NOT_NULL)
	private String FORECAST;
	
	@Column(ColumnName = "RETRIEVAL_DATE")
	private Date RETRIEVAL_DATE;
	
	@Column(ColumnName = "TRANSFERED")
	private Boolean TRANSFERED;

	public Date getFORECAST_DATETIME() {
		return FORECAST_DATETIME;
	}
	public void setFORECAST_DATETIME(Date fORECAST_DATETIME) {
		FORECAST_DATETIME = fORECAST_DATETIME;
	}
	public String getVALID_TIME() {
		return VALID_TIME;
	}
	public void setVALID_TIME(String vALID_TIME) {
		VALID_TIME = vALID_TIME;
	}
	public String getLOCATION_NAME() {
		return LOCATION_NAME;
	}
	public void setLOCATION_NAME(String lOCATION_NAME) {
		LOCATION_NAME = lOCATION_NAME;
	}
	public Double getLOCATION_LAT() {
		return LOCATION_LAT;
	}
	public void setLOCATION_LAT(Double lOCATION_LAT) {
		LOCATION_LAT = lOCATION_LAT;
	}
	public Double getLOCATION_LON() {
		return LOCATION_LON;
	}
	public void setLOCATION_LON(Double lOCATION_LON) {
		LOCATION_LON = lOCATION_LON;
	}
	public String getFORECAST() {
		return FORECAST;
	}
	public void setFORECAST(String fORECAST) {
		FORECAST = fORECAST;
	}
	public Date getRETRIEVAL_DATE() {
		return RETRIEVAL_DATE;
	}
	public void setRETRIEVAL_DATE(Date rETRIEVAL_DATE) {
		RETRIEVAL_DATE = rETRIEVAL_DATE;
	}
	public Boolean getTRANSFERED() {
		return TRANSFERED;
	}
	public void setTRANSFERED(Boolean tRANSFERED) {
		TRANSFERED = tRANSFERED;
	}
	@Override
	public String toString() {
		return "DBEntity_NEA_2HR_NOW_CAST [FORECAST_DATETIME="
				+ FORECAST_DATETIME + ", VALID_TIME=" + VALID_TIME
				+ ", LOCATION_NAME=" + LOCATION_NAME + ", LOCATION_LAT="
				+ LOCATION_LAT + ", LOCATION_LON=" + LOCATION_LON
				+ ", FORECAST=" + FORECAST + ", RETRIEVAL_DATE="
				+ RETRIEVAL_DATE + ", TRANSFERED=" + TRANSFERED + "]";
	}
}
