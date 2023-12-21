package umh.constants;

public class EnvConditionType 
{
	public static final String SUNNY = "SUNNY";
	public static final String RAINY = "RAINY";
	public static final String DRIZZLING = "DRIZZ";
	public static final String CLOUDY = "CLOUDY";
	public static final String HEAVY_RAIN = "HRAIN";
	public static final String THUNDER = "THUNDER"; //or lightning
	public static final String OTHERS = "OTHERS";
	
	//in Hexadecimal
	public static final int SUNNY_INDEX = 0x20; //100000
	public static final int RAINY_INDEX = 0x10; //010000
	public static final int DRIZZLING_INDEX = 0x8; //001000
	public static final int CLOUDY_INDEX = 0x4; //000100
	public static final int HEAVY_RAIN_INDEX = 0x2; //000010
	public static final int THUNDER_INDEX = 0x1; //000001
	public static final int OTHERS_INDEX = 0;
}
