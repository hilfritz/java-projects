package itransport.tem.common.glide;

import java.util.StringTokenizer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.emas.Eway;
import itransport.tem.utils.TEMPpty;

public class DiversionPlan extends ActionGlide {
	private static final Log LOG = LogFactory.getLog(Eway.class);

	private String rampID;
	private int routeID;
	private int volPercentage;
	private int duration;

	public DiversionPlan() {
		this.eqtCtrlType = "DIVERSIONPLAN";
		this.eqtSiteID = "";
	}

	public DiversionPlan(final String rampID, final int routeID, final int volPercentage, final int duration,
			final int delay) throws TEMException {
		try {
			setEqtCtrlType("DIVERSIONPLAN");
			setEqtSiteID("");
			setRampID(rampID);
			setRouteID(routeID);
			setVolPercentage(volPercentage);
			setDelay(delay);
			setDuration(duration);
		} catch (final TEMException teme) {
			LOG.error("Unable to Instantiate DiversionPlan: " + teme.getMessage());
			throw teme;
		}
	}

	public final String getRampID() {
		return this.rampID;
	}

	public final int getRouteID() {
		return this.routeID;
	}

	public final int getVolPercentage() {
		return this.volPercentage;
	}

	public final int getDuration() {
		return this.duration;
	}

	public final void setRampID(final String newrampID) {
		this.rampID = newrampID;
	}

	public final void setRouteID(final int newrouteID) {
		this.routeID = newrouteID;
	}

	public final void setVolPercentage(final int newvolPercentage) throws TEMException {
		if ((newvolPercentage >= 0) && (newvolPercentage <= 100)) {
			this.volPercentage = newvolPercentage;
		} else {
			throw new TEMException("Attempted to set Volume Percentage out of range: " + newvolPercentage);
		}
	}

	public final void setDuration(final int newduration) throws TEMException {
		if ((newduration >= TEMPpty.durationMin) && (newduration <= TEMPpty.durationMax)) {
			this.duration = newduration;
		} else {
			throw new TEMException("Attempted to set DURATION out of range: ".concat(String.valueOf(String
					.valueOf(newduration))));
		}
	}

	public final String getCommandList() {
		final StringBuffer strBuf = new StringBuffer();
		strBuf.append(this.rampID);
		strBuf.append(Action.DELIMETER).append(this.routeID);
		strBuf.append(Action.DELIMETER).append(this.volPercentage);
		strBuf.append(Action.DELIMETER).append(this.delay);
		strBuf.append(Action.DELIMETER).append(this.duration);
		return strBuf.toString();
	}

	public final String getCommandListNoDelay() {
		final StringBuffer strBuf = new StringBuffer();
		strBuf.append(this.rampID);
		strBuf.append(Action.DELIMETER).append(this.routeID);
		strBuf.append(Action.DELIMETER).append(this.volPercentage);
		strBuf.append(Action.DELIMETER).append(this.duration);
		return strBuf.toString();
	}

	public final void setCommandList(final String commandlist) throws TEMException {
		final StringTokenizer strTok = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = strTok.countTokens();
		String newrampID = " ";
		int newrouteID = 0;
		int newvolPercentage = 0;
		int newdelay = 0;
		int newduration = 0;
		try {
			if (numTokens == 5) {
				newrampID = strTok.nextToken();
				newrouteID = Integer.parseInt(strTok.nextToken());
				newvolPercentage = Integer.parseInt(strTok.nextToken());
				newduration = Integer.parseInt(strTok.nextToken());
				newdelay = Integer.parseInt(strTok.nextToken());
			} else {
				LOG.warn("setCommandList(): Format inconsistent with ICD. commandlist=" + commandlist);
			}
			setRampID(newrampID);
			setRouteID(newrouteID);
			setVolPercentage(newvolPercentage);
			setDuration(newduration);
			setDelay(newdelay);
		} catch (final Exception e) {
			LOG.error("setCommandList(): " + e.getMessage(), e);
			throw new TEMException("setCommandList(): " + e.getMessage());
		}
	}

	public final void setCommandListNoDelay(final String commandlist) throws TEMException {
		final StringTokenizer st = new StringTokenizer(commandlist, Action.DELIMETER);
		final int numTokens = st.countTokens();
		String newrampID = " ";
		int newrouteID = 0;
		int newvolPercentage = 0;
		int newduration = 0;
		try {
			if (numTokens == 4) {
				newrampID = st.nextToken();
				newrouteID = Integer.parseInt(st.nextToken());
				newvolPercentage = Integer.parseInt(st.nextToken());
				newduration = Integer.parseInt(st.nextToken());
			} else {
				LOG.warn("setCommandListNoDelay(): Format inconsistent with ICD. commandlist=" + commandlist);
			}
			setRampID(newrampID);
			setRouteID(newrouteID);
			setVolPercentage(newvolPercentage);
			setDuration(newduration);
		} catch (final Exception e) {
			LOG.error("setCommandListNoDelay(): " + e.getMessage(), e);
			throw new TEMException("setCommandListNoDelay(): " + e.getMessage());
		}
	}
}