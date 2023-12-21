package itransport.oim.oie.util.site;

/**
 * <p>
 * Title: SitePhaseTime
 * </p>
 * <p>
 * Description: Used to store Site Phase Time information
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew Keong
 * @version 1.0
 */

public class SitePhaseTime {
	public char phaseID;
	public long phaseTime;

	public SitePhaseTime(char PhaseID, long PhaseTime) {
		phaseID = PhaseID;
		phaseTime = PhaseTime;
	}
}