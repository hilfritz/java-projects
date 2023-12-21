package itransport.tem.common.it;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.Action;
import itransport.tem.ime.TEMException;

/**
 * IT Equipment super class.
 */
public abstract class ActionIt extends Action {
	private static final Log LOG = LogFactory.getLog(ActionIt.class);

	public ActionIt(final String eqtCtrlType) {
		super();
		this.cmdID = "-1";
		this.sysID = "IT";
		this.eqtCtrlType = eqtCtrlType;
		this.eqtSiteID = " ";
		this.delay = 0;
	}

	public final String getCommandList() {
		return Integer.toString(this.delay);
	}

	public final String getCommandListNoDelay() {
		// no command possible
		return "";
	}

	public final void setCommandList(final String commandlist) throws TEMException {
		try {
			final int newdelay = Integer.parseInt(commandlist);
			setDelay(newdelay);
		} catch (final Exception e) {
			LOG.error(this.eqtCtrlType + " setCommandList(): " + e.getMessage());
			throw new TEMException(this.eqtCtrlType + " setCommandList(): " + e.getMessage(), e);
		}
	}

	public void setCommandListNoDelay(final String commandlist) throws TEMException {
		// no command possible
	}

}