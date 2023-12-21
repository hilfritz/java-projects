package itransport.tem.temintf;

public class SIMIPMOE {

	private long simEndTime;
	private float speed;
	private int delay;
	private int density;
	private int timeRestore;
	private String rdName[];

	public SIMIPMOE(long simEndTime, float aveSpeed, int aveDelay, int aveDensity, int timeRestoreLos,
			String roadName[]) {
		this.simEndTime = simEndTime;
		this.speed = aveSpeed;
		this.delay = aveDelay;
		this.density = aveDensity;
		this.timeRestore = timeRestoreLos;
		this.rdName = roadName;
	}

	public long getSIMEndTime() {
		return simEndTime;
	}

	public float getAveSpeed() {
		return speed;
	}

	public int getAveDelay() {
		return delay;
	}

	public int getAveDensity() {
		return density;
	}

	public int getTimeRLOS() {
		return timeRestore;
	}

	public String[] getRoadNameList() {
		return rdName;
	}

}
