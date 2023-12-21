package itransport.tem.temintf;

public class SIMEventImpact {

	private long simEndTime;
	private float speed;
	private int delay;
	private int density;
	private String rdName[];
	private float qLength[];

	public SIMEventImpact(long sim_end_time, float ave_speed, int ave_delay, int ave_density, String Road_Name[],
			float Q_Length[]) {
		this.simEndTime = sim_end_time;
		this.speed = ave_speed;
		this.delay = ave_delay;
		this.density = ave_density;
		this.rdName = Road_Name;
		this.qLength = Q_Length;
	}

	public long getEndTime() {
		return simEndTime;
	}

	public float getAveSpd() {
		return speed;
	}

	public int getAveDelay() {
		return delay;
	}

	public int getAveDensity() {
		return density;
	}

	public String[] getRoadNameList() {
		return rdName;
	}

	public float[] getQLengthList() {
		return qLength;
	}

}
