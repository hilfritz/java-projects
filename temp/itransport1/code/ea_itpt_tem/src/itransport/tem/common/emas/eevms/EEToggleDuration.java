package itransport.tem.common.emas.eevms;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public final class EEToggleDuration {
	private static final Log LOG = LogFactory.getLog(EEToggleDuration.class);

	private String toggleDuration;

	public EEToggleDuration() {
	}

	public EEToggleDuration(final String toggleDuration) {
		setToggleDuration(toggleDuration);
	}

	public String getToggleDuration() {
		return this.toggleDuration;
	}

	public void setToggleDuration(String toggleDuration) {
		this.toggleDuration = toggleDuration;
	}
}
