package itransport.dissem.nea.client.mq.data;

public enum NEA_TYPES {
	// WEATHER_DATA
	DBT_1M_F("DBT 1M F"),
	DBT_1M_F_UNIT("DBT 1M F"),
	TB1_RAINFALL_5MIN_TOTAL_F("TB1 Rainfall 5 Minute Total F"),
	TB1_RAINFALL_5MIN_TOTAL_F_UNIT("TB1 Rainfall 5 Minute Total F"),
	TB1_RAINFALL_30MIN_TOTAL_F("TB1 Rainfall 30 Minute Total F"),
	TB1_RAINFALL_30MIN_TOTAL_F_UNIT("TB1 Rainfall 30 Minute Total F"),
	TB1_RAINFALL_1HR_TOTAL_F("TB1 Rainfall 1 Hour Total F"),
	TB1_RAINFALL_1HR_TOTAL_F_UNIT("TB1 Rainfall 1 Hour Total F"),

	// AMBIENT_PSI
	NPSI("NPSI"),
	NPSI_CO("NPSI_CO"),
	NPSI_SO2("NPSI_SO2"),
	NPSI_NO2("NPSI_NO2"),
	NPSI_O3("NPSI_O3"),
	NPSI_PM10("NPSI_PM10"),
	NPSI_PM25("NPSI_PM25"),
	NPSI_PM25_3HR("NPSI_PM25_3HR"),
	NO2_1HR_MAX("NO2_1HR_MAX"),
	NO2_1HR_MAX_UNIT("NO2_1HR_MAX"),
	O3_8HR_MAX("O3_8HR_MAX"),
	O3_8HR_MAX_UNIT("O3_8HR_MAX"),
	SO2_24HR("SO2_24HR"),
	SO2_24HR_UNIT("SO2_24HR"),
	PM25_24HR("PM25_24HR"),
	PM25_24HR_UNIT("PM25_24HR"),
	PM10_24HR("PM10_24HR"),
	PM10_24HR_UNIT("PM10_24HR"),
	CO_8HR_MAX("CO_8HR_MAX"),
	CO_8HR_MAX_UNIT("CO_8HR_MAX");

	private String type;

	private NEA_TYPES(String type) {
		this.type = type;
	}

	public String getType() {
		return type;
	}
}
