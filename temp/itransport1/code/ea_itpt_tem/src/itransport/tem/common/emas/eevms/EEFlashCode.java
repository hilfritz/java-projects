package itransport.tem.common.emas.eevms;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public final class EEFlashCode {
	private static final Log LOG = LogFactory.getLog(EEFlashCode.class);

	private int flashCode;

	public EEFlashCode() {
	}

	public EEFlashCode(final int flashCode) {
		setFlashCode(flashCode);
	}

	public int getFlashCode() {
		return flashCode;
	}

	public void setFlashCode(int flashCode) {
		this.flashCode = flashCode;
	}

}
