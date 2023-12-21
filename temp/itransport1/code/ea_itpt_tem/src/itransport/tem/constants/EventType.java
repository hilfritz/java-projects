package itransport.tem.constants;

/**
 * This class contain IR type constants
 */
public abstract class EventType {
	public static int DANGER = -1;
	public static int ACCIDENT = 0;
	public static int ROADWORK = 1;
	public static int VEHICLE_BREAKDOWN = 3;
	public static int WEATHER = 4;
	public static int OBSTACLE = 5;
	public static int ROAD_BLOCK = 7;
	public static int HEAVY_TRAFFIC = 8;
	public static int MISCLELLANEOUS = 9;
	public static int DIVERSION = 11;
	public static int FIRE = 15;

	public static final String ACCIDENT_DESC = "ACCIDENT";
	public static final String DANGER_DESC = "DANGER";
	public static final String TRAFFIC_JAM_DESC = "TRAFFIC JAM";
	public static final String ROADWORK_DESC = "ROAD WORKS";
	public static final String VEHICLE_BREAKDOWN_DESC = "VEHICLE BREAKDOWN";
	public static final String WEATHER_DESC = "WEATHER";
	public static final String ROAD_SWEEPING_DESC = "ROAD SWEEPING";
	public static final String TREE_PRUNING_DESC = "TREE PRUNING";
	public static final String PLANT_WATERING_DESC = "PLANT WATERING";
	public static final String BLANK_DESC = "BLANK";

	public static final String DO_NOT_ENTER_DESC = "DO NOT ENTER";
}
