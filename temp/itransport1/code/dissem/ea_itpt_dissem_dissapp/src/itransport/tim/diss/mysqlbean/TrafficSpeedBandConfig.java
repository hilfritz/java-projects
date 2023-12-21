package itransport.tim.diss.mysqlbean;

public class TrafficSpeedBandConfig {
	private int	band;
	private int	speedLowerBound;
	/*-----------------WangDa add for SpeedBand Configuration-------------*/
	private int speedUpperBound;
	
	public TrafficSpeedBandConfig() {
	}
	/*-----------------WangDa modified for SpeedBand Configuration-------------*/
	public TrafficSpeedBandConfig(int band, int speedLowerBound, int speedUpperBound) {
		this.setBand(band);
		this.setSpeedLowerBound(speedLowerBound);
		this.setSpeedUpperBound(speedUpperBound);
	}

	public void setBand(int band) {
		this.band = band;
	}

	public int getBand() {
		return band;
	}

	public void setSpeedLowerBound(int speedLowerBound) {
		this.speedLowerBound = speedLowerBound;
	}
	
	/*-----------------WangDa add for SpeedBand Configuration-------------*/
	public void setSpeedUpperBound(int speedUpperBound) {
		this.speedUpperBound = speedUpperBound;
	}
	
	public int getSpeedLowerBound() {
		return speedLowerBound;
	}
	
	/*-----------------WangDa add for SpeedBand Configuration-------------*/
	public int getSpeedUpperBound() {
		return speedUpperBound;
	}
}
