package itransport.dissem.nea.client.dao.entity;

import java.util.Date;

import itransport.dao.annotation.Column;
import itransport.dao.annotation.Table;

@Table(TableName = "NEA_24HR_FORECAST")
public class Entity_NEA_24HR_FORECAST {

	@Column(ColumnName = "FORECAST_DATETIME", PrimaryKey = true)
	private Date FORECAST_DATETIME;

	@Column(ColumnName = "TEMPERATURE_HIGH")
	private Double TEMPERATURE_HIGH;

	@Column(ColumnName = "TEMPERATURE_LOW")
	private Double TEMPERATURE_LOW;

	@Column(ColumnName = "TEMPERATURE_UNIT")
	private String TEMPERATURE_UNIT;

	@Column(ColumnName = "RELATIVE_HUMIDITY_HIGH")
	private Double RELATIVE_HUMIDITY_HIGH;

	@Column(ColumnName = "RELATIVE_HUMIDITY_LOW")
	private Double RELATIVE_HUMIDITY_LOW;

	@Column(ColumnName = "RELATIVE_HUMIDITY_UNIT")
	private String RELATIVE_HUMIDITY_UNIT;

	@Column(ColumnName = "WIND_DIRECTION")
	private String WIND_DIRECTION;

	@Column(ColumnName = "WIND_SPEED")
	private String WIND_SPEED;

	@Column(ColumnName = "FORECAST_WHOLE_SINGPAORE")
	private String FORECAST_WHOLE_SINGPAORE;

	@Column(ColumnName = "FORECAST_TEXT")
	private String FORECAST_TEXT;

	@Column(ColumnName = "FORECAST_PAST")
	private String FORECAST_PAST;

	@Column(ColumnName = "NIGHT_PERIOD")
	private String NIGHT_PERIOD;

	@Column(ColumnName = "NIGHT_WF_EAST")
	private String NIGHT_WF_EAST;

	@Column(ColumnName = "NIGHT_WF_WEST")
	private String NIGHT_WF_WEST;

	@Column(ColumnName = "NIGHT_WF_NORTH")
	private String NIGHT_WF_NORTH;

	@Column(ColumnName = "NIGHT_WF_SOUTH")
	private String NIGHT_WF_SOUTH;

	@Column(ColumnName = "NIGHT_WF_CENTRAL")
	private String NIGHT_WF_CENTRAL;

	@Column(ColumnName = "MORNING_PERIOD")
	private String MORNING_PERIOD;

	@Column(ColumnName = "MORNING_WF_EAST")
	private String MORNING_WF_EAST;

	@Column(ColumnName = "MORNING_WF_WEST")
	private String MORNING_WF_WEST;

	@Column(ColumnName = "MORNING_WF_NORTH")
	private String MORNING_WF_NORTH;

	@Column(ColumnName = "MORNING_WF_SOUTH")
	private String MORNING_WF_SOUTH;

	@Column(ColumnName = "MORNING_WF_CENTRAL")
	private String MORNING_WF_CENTRAL;

	@Column(ColumnName = "AFTERNOON_WF_PERIOD")
	private String AFTERNOON_WF_PERIOD;

	@Column(ColumnName = "AFTERNOON_WF_EAST")
	private String AFTERNOON_WF_EAST;

	@Column(ColumnName = "AFTERNOON_WF_WEST")
	private String AFTERNOON_WF_WEST;

	@Column(ColumnName = "AFTERNOON_WF_NORTH")
	private String AFTERNOON_WF_NORTH;

	@Column(ColumnName = "AFTERNOON_WF_SOUTH")
	private String AFTERNOON_WF_SOUTH;

	@Column(ColumnName = "AFTERNOON_WF_CENTRAL")
	private String AFTERNOON_WF_CENTRAL;

	@Column(ColumnName = "NEXT_NIGHT_WF_PERIOD")
	private String NEXT_NIGHT_WF_PERIOD;

	@Column(ColumnName = "NEXT_NIGHT_WF_EAST")
	private String NEXT_NIGHT_WF_EAST;

	@Column(ColumnName = "NEXT_NIGHT_WF_WEST")
	private String NEXT_NIGHT_WF_WEST;

	@Column(ColumnName = "NEXT_NIGHT_WF_NORTH")
	private String NEXT_NIGHT_WF_NORTH;

	@Column(ColumnName = "NEXT_NIGHT_WF_SOUTH")
	private String NEXT_NIGHT_WF_SOUTH;

	@Column(ColumnName = "NEXT_NIGHT_WF_CENTRAL")
	private String NEXT_NIGHT_WF_CENTRAL;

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

	public Double getTEMPERATURE_HIGH() {
		return TEMPERATURE_HIGH;
	}

	public void setTEMPERATURE_HIGH(Double tEMPERATURE_HIGH) {
		TEMPERATURE_HIGH = tEMPERATURE_HIGH;
	}

	public Double getTEMPERATURE_LOW() {
		return TEMPERATURE_LOW;
	}

	public void setTEMPERATURE_LOW(Double tEMPERATURE_LOW) {
		TEMPERATURE_LOW = tEMPERATURE_LOW;
	}

	public String getTEMPERATURE_UNIT() {
		return TEMPERATURE_UNIT;
	}

	public void setTEMPERATURE_UNIT(String tEMPERATURE_UNIT) {
		TEMPERATURE_UNIT = tEMPERATURE_UNIT;
	}

	public Double getRELATIVE_HUMIDITY_HIGH() {
		return RELATIVE_HUMIDITY_HIGH;
	}

	public void setRELATIVE_HUMIDITY_HIGH(Double rELATIVE_HUMIDITY_HIGH) {
		RELATIVE_HUMIDITY_HIGH = rELATIVE_HUMIDITY_HIGH;
	}

	public Double getRELATIVE_HUMIDITY_LOW() {
		return RELATIVE_HUMIDITY_LOW;
	}

	public void setRELATIVE_HUMIDITY_LOW(Double rELATIVE_HUMIDITY_LOW) {
		RELATIVE_HUMIDITY_LOW = rELATIVE_HUMIDITY_LOW;
	}

	public String getRELATIVE_HUMIDITY_UNIT() {
		return RELATIVE_HUMIDITY_UNIT;
	}

	public void setRELATIVE_HUMIDITY_UNIT(String rELATIVE_HUMIDITY_UNIT) {
		RELATIVE_HUMIDITY_UNIT = rELATIVE_HUMIDITY_UNIT;
	}

	public String getWIND_DIRECTION() {
		return WIND_DIRECTION;
	}

	public void setWIND_DIRECTION(String wIND_DIRECTION) {
		WIND_DIRECTION = wIND_DIRECTION;
	}

	public String getWIND_SPEED() {
		return WIND_SPEED;
	}

	public void setWIND_SPEED(String wIND_SPEED) {
		WIND_SPEED = wIND_SPEED;
	}

	public String getFORECAST_WHOLE_SINGPAORE() {
		return FORECAST_WHOLE_SINGPAORE;
	}

	public void setFORECAST_WHOLE_SINGPAORE(String fORECAST_WHOLE_SINGPAORE) {
		FORECAST_WHOLE_SINGPAORE = fORECAST_WHOLE_SINGPAORE;
	}

	public String getFORECAST_TEXT() {
		return FORECAST_TEXT;
	}

	public void setFORECAST_TEXT(String fORECAST_TEXT) {
		FORECAST_TEXT = fORECAST_TEXT;
	}

	public String getFORECAST_PAST() {
		return FORECAST_PAST;
	}

	public void setFORECAST_PAST(String fORECAST_PAST) {
		FORECAST_PAST = fORECAST_PAST;
	}

	public String getNIGHT_PERIOD() {
		return NIGHT_PERIOD;
	}

	public void setNIGHT_PERIOD(String nIGHT_PERIOD) {
		NIGHT_PERIOD = nIGHT_PERIOD;
	}

	public String getNIGHT_WF_EAST() {
		return NIGHT_WF_EAST;
	}

	public void setNIGHT_WF_EAST(String nIGHT_WF_EAST) {
		NIGHT_WF_EAST = nIGHT_WF_EAST;
	}

	public String getNIGHT_WF_WEST() {
		return NIGHT_WF_WEST;
	}

	public void setNIGHT_WF_WEST(String nIGHT_WF_WEST) {
		NIGHT_WF_WEST = nIGHT_WF_WEST;
	}

	public String getNIGHT_WF_NORTH() {
		return NIGHT_WF_NORTH;
	}

	public void setNIGHT_WF_NORTH(String nIGHT_WF_NORTH) {
		NIGHT_WF_NORTH = nIGHT_WF_NORTH;
	}

	public String getNIGHT_WF_SOUTH() {
		return NIGHT_WF_SOUTH;
	}

	public void setNIGHT_WF_SOUTH(String nIGHT_WF_SOUTH) {
		NIGHT_WF_SOUTH = nIGHT_WF_SOUTH;
	}

	public String getNIGHT_WF_CENTRAL() {
		return NIGHT_WF_CENTRAL;
	}

	public void setNIGHT_WF_CENTRAL(String nIGHT_WF_CENTRAL) {
		NIGHT_WF_CENTRAL = nIGHT_WF_CENTRAL;
	}

	public String getMORNING_PERIOD() {
		return MORNING_PERIOD;
	}

	public void setMORNING_PERIOD(String mORNING_PERIOD) {
		MORNING_PERIOD = mORNING_PERIOD;
	}

	public String getMORNING_WF_EAST() {
		return MORNING_WF_EAST;
	}

	public void setMORNING_WF_EAST(String mORNING_WF_EAST) {
		MORNING_WF_EAST = mORNING_WF_EAST;
	}

	public String getMORNING_WF_WEST() {
		return MORNING_WF_WEST;
	}

	public void setMORNING_WF_WEST(String mORNING_WF_WEST) {
		MORNING_WF_WEST = mORNING_WF_WEST;
	}

	public String getMORNING_WF_NORTH() {
		return MORNING_WF_NORTH;
	}

	public void setMORNING_WF_NORTH(String mORNING_WF_NORTH) {
		MORNING_WF_NORTH = mORNING_WF_NORTH;
	}

	public String getMORNING_WF_SOUTH() {
		return MORNING_WF_SOUTH;
	}

	public void setMORNING_WF_SOUTH(String mORNING_WF_SOUTH) {
		MORNING_WF_SOUTH = mORNING_WF_SOUTH;
	}

	public String getMORNING_WF_CENTRAL() {
		return MORNING_WF_CENTRAL;
	}

	public void setMORNING_WF_CENTRAL(String mORNING_WF_CENTRAL) {
		MORNING_WF_CENTRAL = mORNING_WF_CENTRAL;
	}

	public String getAFTERNOON_WF_PERIOD() {
		return AFTERNOON_WF_PERIOD;
	}

	public void setAFTERNOON_WF_PERIOD(String aFTERNOON_WF_PERIOD) {
		AFTERNOON_WF_PERIOD = aFTERNOON_WF_PERIOD;
	}

	public String getAFTERNOON_WF_EAST() {
		return AFTERNOON_WF_EAST;
	}

	public void setAFTERNOON_WF_EAST(String aFTERNOON_WF_EAST) {
		AFTERNOON_WF_EAST = aFTERNOON_WF_EAST;
	}

	public String getAFTERNOON_WF_WEST() {
		return AFTERNOON_WF_WEST;
	}

	public void setAFTERNOON_WF_WEST(String aFTERNOON_WF_WEST) {
		AFTERNOON_WF_WEST = aFTERNOON_WF_WEST;
	}

	public String getAFTERNOON_WF_NORTH() {
		return AFTERNOON_WF_NORTH;
	}

	public void setAFTERNOON_WF_NORTH(String aFTERNOON_WF_NORTH) {
		AFTERNOON_WF_NORTH = aFTERNOON_WF_NORTH;
	}

	public String getAFTERNOON_WF_SOUTH() {
		return AFTERNOON_WF_SOUTH;
	}

	public void setAFTERNOON_WF_SOUTH(String aFTERNOON_WF_SOUTH) {
		AFTERNOON_WF_SOUTH = aFTERNOON_WF_SOUTH;
	}

	public String getAFTERNOON_WF_CENTRAL() {
		return AFTERNOON_WF_CENTRAL;
	}

	public void setAFTERNOON_WF_CENTRAL(String aFTERNOON_WF_CENTRAL) {
		AFTERNOON_WF_CENTRAL = aFTERNOON_WF_CENTRAL;
	}

	public String getNEXT_NIGHT_WF_PERIOD() {
		return NEXT_NIGHT_WF_PERIOD;
	}

	public void setNEXT_NIGHT_WF_PERIOD(String nEXT_NIGHT_WF_PERIOD) {
		NEXT_NIGHT_WF_PERIOD = nEXT_NIGHT_WF_PERIOD;
	}

	public String getNEXT_NIGHT_WF_EAST() {
		return NEXT_NIGHT_WF_EAST;
	}

	public void setNEXT_NIGHT_WF_EAST(String nEXT_NIGHT_WF_EAST) {
		NEXT_NIGHT_WF_EAST = nEXT_NIGHT_WF_EAST;
	}

	public String getNEXT_NIGHT_WF_WEST() {
		return NEXT_NIGHT_WF_WEST;
	}

	public void setNEXT_NIGHT_WF_WEST(String nEXT_NIGHT_WF_WEST) {
		NEXT_NIGHT_WF_WEST = nEXT_NIGHT_WF_WEST;
	}

	public String getNEXT_NIGHT_WF_NORTH() {
		return NEXT_NIGHT_WF_NORTH;
	}

	public void setNEXT_NIGHT_WF_NORTH(String nEXT_NIGHT_WF_NORTH) {
		NEXT_NIGHT_WF_NORTH = nEXT_NIGHT_WF_NORTH;
	}

	public String getNEXT_NIGHT_WF_SOUTH() {
		return NEXT_NIGHT_WF_SOUTH;
	}

	public void setNEXT_NIGHT_WF_SOUTH(String nEXT_NIGHT_WF_SOUTH) {
		NEXT_NIGHT_WF_SOUTH = nEXT_NIGHT_WF_SOUTH;
	}

	public String getNEXT_NIGHT_WF_CENTRAL() {
		return NEXT_NIGHT_WF_CENTRAL;
	}

	public void setNEXT_NIGHT_WF_CENTRAL(String nEXT_NIGHT_WF_CENTRAL) {
		NEXT_NIGHT_WF_CENTRAL = nEXT_NIGHT_WF_CENTRAL;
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
		return "Entity_NEA_24HR_FORECAST [FORECAST_DATETIME="
				+ FORECAST_DATETIME + ", TEMPERATURE_HIGH=" + TEMPERATURE_HIGH
				+ ", TEMPERATURE_LOW=" + TEMPERATURE_LOW
				+ ", TEMPERATURE_UNIT=" + TEMPERATURE_UNIT
				+ ", RELATIVE_HUMIDITY_HIGH=" + RELATIVE_HUMIDITY_HIGH
				+ ", RELATIVE_HUMIDITY_LOW=" + RELATIVE_HUMIDITY_LOW
				+ ", RELATIVE_HUMIDITY_UNIT=" + RELATIVE_HUMIDITY_UNIT
				+ ", WIND_DIRECTION=" + WIND_DIRECTION + ", WIND_SPEED="
				+ WIND_SPEED + ", FORECAST_WHOLE_SINGPAORE="
				+ FORECAST_WHOLE_SINGPAORE + ", FORECAST_TEXT=" + FORECAST_TEXT
				+ ", FORECAST_PAST=" + FORECAST_PAST + ", NIGHT_PERIOD="
				+ NIGHT_PERIOD + ", NIGHT_WF_EAST=" + NIGHT_WF_EAST
				+ ", NIGHT_WF_WEST=" + NIGHT_WF_WEST + ", NIGHT_WF_NORTH="
				+ NIGHT_WF_NORTH + ", NIGHT_WF_SOUTH=" + NIGHT_WF_SOUTH
				+ ", NIGHT_WF_CENTRAL=" + NIGHT_WF_CENTRAL
				+ ", MORNING_PERIOD=" + MORNING_PERIOD + ", MORNING_WF_EAST="
				+ MORNING_WF_EAST + ", MORNING_WF_WEST=" + MORNING_WF_WEST
				+ ", MORNING_WF_NORTH=" + MORNING_WF_NORTH
				+ ", MORNING_WF_SOUTH=" + MORNING_WF_SOUTH
				+ ", MORNING_WF_CENTRAL=" + MORNING_WF_CENTRAL
				+ ", AFTERNOON_WF_PERIOD=" + AFTERNOON_WF_PERIOD
				+ ", AFTERNOON_WF_EAST=" + AFTERNOON_WF_EAST
				+ ", AFTERNOON_WF_WEST=" + AFTERNOON_WF_WEST
				+ ", AFTERNOON_WF_NORTH=" + AFTERNOON_WF_NORTH
				+ ", AFTERNOON_WF_SOUTH=" + AFTERNOON_WF_SOUTH
				+ ", AFTERNOON_WF_CENTRAL=" + AFTERNOON_WF_CENTRAL
				+ ", NEXT_NIGHT_WF_PERIOD=" + NEXT_NIGHT_WF_PERIOD
				+ ", NEXT_NIGHT_WF_EAST=" + NEXT_NIGHT_WF_EAST
				+ ", NEXT_NIGHT_WF_WEST=" + NEXT_NIGHT_WF_WEST
				+ ", NEXT_NIGHT_WF_NORTH=" + NEXT_NIGHT_WF_NORTH
				+ ", NEXT_NIGHT_WF_SOUTH=" + NEXT_NIGHT_WF_SOUTH
				+ ", NEXT_NIGHT_WF_CENTRAL=" + NEXT_NIGHT_WF_CENTRAL
				+ ", RETRIEVAL_DATE=" + RETRIEVAL_DATE + ", TRANSFERED="
				+ TRANSFERED + "]";
	}
}
