package itransport.tem.common.glide;

import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

/**
 * Green Window Request.
 * <ul>
 * <li>sysID = "GL"</li>
 * <li>eqtCtrlType = "GWR"</li>
 * </ul>
 */
public class GreenWindowRequest extends ActionGlide {
	private static final Log LOG = LogFactory.getLog(GreenWindowRequest.class);
	private int starttime;
	private int duration;
	private int phase;
	private String[] multipleSiteID;

	public GreenWindowRequest() {
		super();
		this.eqtCtrlType = "GWR";
	}

	public GreenWindowRequest(final String[] newMultipleSiteId, final int newstarttime, final int newduration,
			final int newphase, final int newdelay) throws TEMException {
		this();
		try {
			// TODO: francois - 2009/10/20: is this correct? shouldn't we copy
			// the array?
			this.multipleSiteID = newMultipleSiteId;

			setStartTime(newstarttime);
			setDuration(newduration);
			setPhase(newphase);
			setDelay(newdelay);
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate GreenWindowRequest: " + teme.getMessage(), teme);
			throw teme;
		}
	}

	public final int getPhase() {
		return this.phase;
	}

	public final int getStartTime() {
		return this.starttime;
	}

	public final int getDuration() {
		return this.duration;
	}

	public final void setPhase(final int newphase) {
		this.phase = newphase;
	}

	public final void setStartTime(final int newstarttime) {
		this.starttime = newstarttime;
	}

	public final void setDuration(final int newduration) throws TEMException {
		if ((newduration >= TEMPpty.durationMin) && (newduration <= TEMPpty.durationMax)) {
			this.duration = newduration;
		} else {
			throw new TEMException("Attempted to set DURATION out of range: " + newduration);
		}
	}

	public final String getCommandList() {
		String str = String.valueOf(new StringBuffer(this.multipleSiteID[0]).append(Action.LINE_DELIMETER).append(
				this.starttime).append(Action.LINE_DELIMETER).append(this.duration).append(Action.LINE_DELIMETER)
				.append(this.phase));

		for (int i = 1; i < this.multipleSiteID.length; ++i) {
			str = String.valueOf(new StringBuffer(str).append(Action.DELIMETER).append(this.multipleSiteID[i]).append(
					Action.LINE_DELIMETER).append(this.starttime).append(Action.LINE_DELIMETER).append(this.duration)
					.append(Action.LINE_DELIMETER).append(this.phase));
		}

		str = String.valueOf(new StringBuffer(str).append(Action.DELIMETER).append(this.delay));
		return str;
	}

	public final String getCommandListNoDelay() {
		String str = "";
		str = String.valueOf(new StringBuffer(this.multipleSiteID[0]).append(Action.LINE_DELIMETER)
				.append(this.starttime).append(Action.LINE_DELIMETER).append(this.duration).append(
						Action.LINE_DELIMETER).append(this.phase));

		for (int i = 1; i < this.multipleSiteID.length; ++i) {
			str = String.valueOf(new StringBuffer(str).append(Action.DELIMETER).append(this.multipleSiteID[i]).append(
					Action.LINE_DELIMETER).append(this.starttime).append(Action.LINE_DELIMETER).append(this.duration)
					.append(Action.LINE_DELIMETER).append(this.phase));
		}

		return str;
	}

	public final void setCommandList(final String commandlist) throws TEMException {
		final StringTokenizer stCmd = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numSites = stCmd.countTokens() - 1;
		int newstarttime = 0;
		int newduration = 0;
		int newphase = 0;
		int newdelay = 0;

		this.multipleSiteID = new String[numSites];
		try {
			for (int ctr = 0; ctr < numSites; ctr++) {
				final String strOneSite = stCmd.nextToken();
				final StringTokenizer stLine = new StringTokenizer(strOneSite, Action.LINE_DELIMETER);

				this.multipleSiteID[ctr] = stLine.nextToken();
				newstarttime = Integer.parseInt(stLine.nextToken());
				newduration = Integer.parseInt(stLine.nextToken());
				newphase = Integer.parseInt(stLine.nextToken());

				setStartTime(newstarttime);
				setDuration(newduration);
				setPhase(newphase);
			}
			newdelay = Integer.parseInt(stCmd.nextToken());
			setDelay(newdelay);
		} catch (final NumberFormatException e) {
			LOG.error("NumberFormatException: " + e.getMessage(), e);
			throw new TEMException("NumberFormatException: " + e.getMessage(), e);
		} catch (final TEMException teme) {
			LOG.error("Unable to set command list: " + teme.getMessage());
			throw teme;
		}
	}

	public final void setCommandListNoDelay(final String commandlist) throws TEMException {
		final StringTokenizer stCmd = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numSites = stCmd.countTokens();
		int newstarttime = 0;
		int newduration = 0;
		int newphase = 0;

		this.multipleSiteID = new String[numSites];
		try {
			for (int ctr = 0; ctr < numSites; ctr++) {
				final String strOneSite = stCmd.nextToken();
				final StringTokenizer stLine = new StringTokenizer(strOneSite, Action.LINE_DELIMETER);

				this.multipleSiteID[ctr] = stLine.nextToken();
				newstarttime = Integer.parseInt(stLine.nextToken());
				newduration = Integer.parseInt(stLine.nextToken());
				newphase = Integer.parseInt(stLine.nextToken());

				setStartTime(newstarttime);
				setDuration(newduration);
				setPhase(newphase);
			}
		} catch (final NumberFormatException e) {
			LOG.error("NumberFormatException: " + e.getMessage(), e);
			throw new TEMException("NumberFormatException: " + e.getMessage(), e);
		} catch (final TEMException teme) {
			LOG.error("Unable to set command list: " + teme.getMessage());
			throw teme;
		}
	}
}