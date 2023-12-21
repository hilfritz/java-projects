package itransport.tpeg.logic;

import itransport.tpeg.db.TpegDAO;
import itransport.tpeg.utils.TpegConstants;
import itransport.tpeg.utils.TpegUtil;

import java.text.NumberFormat;

/**
 * This class will handle the logic for generation of TPEG Message ID
 * 
 * @author kokkuan.ang
 * 
 */
public class TpegMessageIdGenerator {

	/**
	 * Generate TPEG Message ID for Incident
	 * 
	 * @param irId
	 * @return
	 */
	public static String generateIncidentMessageId(int irId) {
		NumberFormat nf = TpegUtil.getNumberFormatter(TpegConstants.TPEG_MESSAGE_ID_LENGTH_AFTER_PREFIX);

		// Concatenate the prefix and IR ID
		return TpegConstants.TPEG_MESSAGE_ID_INCIDENT_PREFIX + nf.format(irId);
	}

	/**
	 * Generate TPEG Message ID for non Incident
	 * 
	 * @return
	 */
	public static String generateNonIncidentMessageId() {
		NumberFormat nf = TpegUtil.getNumberFormatter(TpegConstants.TPEG_MESSAGE_ID_LENGTH_AFTER_PREFIX);

		// Concatenate the prefix and node id
		return TpegConstants.TPEG_MESSAGE_ID_NON_INCIDENT_PREFIX + nf.format(TpegDAO.getNextMessageId());
	}
}
