package itransport.diss.data;

public class TrafficSpeedBandConfig {
	private int	band;
	private int	speedLowerBound;
	private int speedUpperBound;

	public TrafficSpeedBandConfig() {
	}
	/*-------------WangDa modified to include SpeedBand Configuration in the XML file--------------*/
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
	/*-------------WangDa added to include SpeedBand Configuration in the XML file--------------*/
	public void setSpeedUpperBound(int speedUpperBound)	{
		this.speedUpperBound = speedUpperBound;
	}

	public int getSpeedLowerBound() {
		return speedLowerBound;
	}
	/*-------------WangDa added to include SpeedBand Configuration in the XML file--------------*/
	public int getSpeedUpperBound(){
		return speedUpperBound;
	}
}
