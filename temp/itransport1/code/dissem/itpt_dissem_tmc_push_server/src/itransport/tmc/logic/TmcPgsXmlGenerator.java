package itransport.tmc.logic;

import itransport.tmc.dataobject.TmcPgsDO;
import itransport.tmc.db.TmcDAO;
import itransport.tmc.utils.TmcConstants;
import itransport.tmc.utils.TmcPushConfigs;
import itransport.tmc.utils.TmcUtil;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;

/**
 * This class will handle the generation of TMC PGS XML
 * 
 * @author kokkuan.ang
 * 
 */
public class TmcPgsXmlGenerator {
	private static final Logger	log	= Logger.getLogger(TmcPgsXmlGenerator.class);

	/**
	 * This method will generate the TMC PGS XML file
	 * 
	 * @throws Exception
	 */
	public static void generateTmcPgsXml() throws Exception {
		try {
			log.info("Generating TMC PGS XML Start");
			List<TmcPgsDO> pgs = TmcDAO.retrievePGS();
			log.info("Size of PGS from database: " + pgs.size());

			Date currentDate = new Date();
			ByteArrayOutputStream byteArrayOutputStream = TmcUtil.getNewByteArrayOutputStream();

			// Write header
			TmcXmlTagGenerator.generateHeader(byteArrayOutputStream, currentDate);

			// Write tmc messages
			List<Integer> canceledCmsIds = generateTmcMessages(byteArrayOutputStream, pgs);

			// Write footer
			TmcXmlTagGenerator.generateFooter(byteArrayOutputStream);

			// Write byteArrayOutputStream to file and rename it
			TmcXmlHandler.saveToXmlFile(byteArrayOutputStream,
					currentDate,
					TmcPushConfigs.getXmlPgsFolder(),
					TmcConstants.TMC_PGS_XML_FILENAME_PREFIX);

			// Update DB for canceled TMC PGS
			updateForCanceledPgs(canceledCmsIds);
		} catch (Exception ex) {
			log.error("Error in generateTmcPgsXml", ex);
			throw ex;
		}

		log.info("Generating TMC PGS XML End");
	}

	/**
	 * Write the TMC messages, return a list of Pgs's CMS IDs that are going to
	 * be cancelled
	 * 
	 * @param byteArrayOutputStream
	 * @param pgs
	 * @return
	 * @throws Exception
	 */
	private static List<Integer>
			generateTmcMessages(ByteArrayOutputStream byteArrayOutputStream, List<TmcPgsDO> pgs) throws Exception {
		List<Integer> canceledCmsIds = new ArrayList<Integer>();
		Iterator<TmcPgsDO> it = pgs.iterator();
		while (it.hasNext()) {
			TmcPgsDO pg = (TmcPgsDO) it.next();
			log.info("Processing PGS: " + pg.getCmsId());

			// If cancellation message is already sent for TMC, skip
			// processing this PGS
			if (pg.isTmcEnded()) {
				log.info("Cancellation message have already been sent, skipping PGS");
				continue;
			}

			// Start to generate the tmc messages
			if (requiredToGenerateCancellationMessage(pg)) {
				// Generate TMC cancel message and save CMS ID into the
				// arraylist
				generateCancellationMessage(byteArrayOutputStream, pg);
				canceledCmsIds.add(pg.getCmsId());
			} else {
				generateTmcMessage(byteArrayOutputStream, pg);
			}
		}

		return canceledCmsIds;
	}

	/**
	 * Update the database for the canceled PGS
	 * 
	 * @param
	 */
	private static void updateForCanceledPgs(List<Integer> canceledCmsIds) {

		// If there are PGS to be canceled
		if (canceledCmsIds.size() > 0) {

			Iterator<Integer> it = canceledCmsIds.iterator();
			while (it.hasNext()) {
				Integer cmsId = (Integer) it.next();
				TmcDAO.setTmcPgsEnd(cmsId, true);
			}
		}

	}

	/**
	 * This method is to detemine whether to generate the cancellation message
	 * for PGS
	 * 
	 * @param pg
	 * @return
	 */
	private static boolean requiredToGenerateCancellationMessage(TmcPgsDO pg) {
		// Last Update Date more than 1 hour ago
		if (pg.getLastUpdate().before(TmcUtil.generateDateByHourDifference(-1))) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * This method will generate the cancellation message
	 * 
	 * @param byteArrayOutputStream
	 * @param pg
	 * @throws Exception
	 */
	private static void
			generateCancellationMessage(ByteArrayOutputStream byteArrayOutputStream, TmcPgsDO pg) throws Exception {
		try {
			String locationCode = TmcLocationCodeGenerator.generatePgsLocationCode(pg);

			// If no location code, ignore the PGS
			if (locationCode == null) {
				log.info("No TMC Location Code for PGS: " + pg.getCmsId() + ", skip generating this TMC Message");
				return;
			} else {
				String messageId = TmcMessageIdGenerator.generatePgsMessageId(pg.getCmsId());
				log.info("Start to generate TMC Cancellation Message for PGS: cmsId=" + pg.getCmsId() + ", messageId="
							+ messageId + ",locationCode=" + locationCode);

				String timestamp = TmcUtil.getTimeStamp(pg.getLastUpdate());
				String duration = "0";
				String seqId = "0";
				String updateClassId = TmcConstants.TMC_UPDATE_CLASS_ID_PGS;
				String eventCode = TmcConstants.TMC_CANCEL_EVENT_CODE_PGS;
				String direction = "";
				String extend = "";
				String quantifier = "";

				// Generate tag
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlStartTagWithNewLine("EventMessage").getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("MessageID", messageId).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("TimeStamp", timestamp).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("Duration", duration).getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlStartTagWithNewLine("AlertC").getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("SeqID", seqId).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("UpdateClassID", updateClassId)
																.getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("LocationCode", locationCode)
																.getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("EventCode", eventCode).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("Direction", direction).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("Extent", extend).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("Quantifier", quantifier).getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlEndTag("AlertC").getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlEndTag("EventMessage").getBytes());
			}
		} catch (Exception ex) {
			log.error("Error in generateCancellationMessage!", ex);
			throw ex;
		}
	}

	/**
	 * This method will generate the TMC message
	 * 
	 * @param byteArrayOutputStream
	 * @param alarm
	 * @throws Exception
	 */
	private static void generateTmcMessage(ByteArrayOutputStream byteArrayOutputStream, TmcPgsDO pg) throws Exception {
		try {
			String locationCode = TmcLocationCodeGenerator.generatePgsLocationCode(pg);

			// If no location code, ignore the PGS
			if (locationCode == null) {
				log.info("No TMC Location Code for PGS: " + pg.getCmsId() + ", skip generating this TMC Message");
				return;
			} else {
				String messageId = TmcMessageIdGenerator.generatePgsMessageId(pg.getCmsId());
				log.info("Start to generate TMC Message for PGS: cmsId=" + pg.getCmsId() + ", messageId=" + messageId
							+ ",locationCode=" + locationCode);

				String timestamp = TmcUtil.getTimeStamp(pg.getLastUpdate());
				String duration = "0";
				String seqId = "0";
				String updateClassId = TmcConstants.TMC_UPDATE_CLASS_ID_PGS;

				String eventCode = null;
				String quantifier = "";
				// If no more car park space
				if (pg.getAvailability() == 0) {
					eventCode = TmcConstants.TMC_EVENT_CODE_PGS_FULL;
				} else {
					eventCode = TmcConstants.TMC_EVENT_CODE_PGS_PERCENT_FULL;

					int numberFull = pg.getCapacity() - pg.getAvailability();
					double percentageFull = (double) numberFull / pg.getCapacity() * 100;
					quantifier = "" + (int) percentageFull;
				}

				String direction = "0";
				String extend = "0";

				// Generate tag
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlStartTagWithNewLine("EventMessage").getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("MessageID", messageId).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("TimeStamp", timestamp).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("Duration", duration).getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlStartTagWithNewLine("AlertC").getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("SeqID", seqId).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("UpdateClassID", updateClassId)
																.getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("LocationCode", locationCode)
																.getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("EventCode", eventCode).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("Direction", direction).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("Extent", extend).getBytes());
				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlTagWithValue("Quantifier", quantifier).getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlEndTag("AlertC").getBytes());

				byteArrayOutputStream.write(TmcXmlTagGenerator.getXmlEndTag("EventMessage").getBytes());
			}
		} catch (Exception ex) {
			log.error("Error in generateTmcMessage!", ex);
			throw ex;
		}
	}
}
