package itransport.tem.common.emas;

import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.common.emas.eevms.EEColorCodes;
import itransport.tem.common.emas.eevms.EEFlashCode;
import itransport.tem.common.emas.eevms.EELines;
import itransport.tem.common.emas.eevms.EEPictoCodes;
import itransport.tem.common.emas.eevms.EETemplate;
import itransport.tem.common.emas.eevms.EEToggleDuration;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.ConcurrentHashMap;
import itransport.tem.utils.TEMPpty;
import itransport.utils.StringUtil;

public abstract class FullGraphicSign extends ActionEmas {
	private static final Log LOG = LogFactory.getLog(FullGraphicSign.class);

	public static final int FULLGRAPHIC_TOKENS_LENGTH = 10;

	private int page = 1;

	/**
	 * Msg shall consist of all the characters in the lines of VMS, using "," for line separation and "/" for
	 * toggling.
	 */
	private int msgPriority = 0;

	/** To use ConcurrentHashMap for thread safe and ConcurrentHashMap is not allowing null value */
	private Map flashCodes = new ConcurrentHashMap();
	private Map lines = new ConcurrentHashMap();
	private Map pictoCodes = new ConcurrentHashMap();
	private Map colorCodes = new ConcurrentHashMap();
	private Map toggleDurations = new ConcurrentHashMap();
	private Map templates = new ConcurrentHashMap();

	public void init() {
		flashCodes.put(new Integer(getPage()), new EEFlashCode());
		toggleDurations.put(new Integer(getPage()), new EEToggleDuration());
		templates.put(new Integer(getPage()), new EETemplate());
	}

	public void setPage(final int page) {
		this.page = page;
	}

	private int getPage() {
		return this.page;
	}

	/** Handle multiple pages */
	public final EEFlashCode getFlashCode(final int page) {
		return ((EEFlashCode) flashCodes.get(new Integer(page)));
	}

	/** Handle multiple pages */
	public final void setFlashCode(final int page, final int newFlashCode) throws TEMException {
		if ((newFlashCode >= TEMPpty.flashMin) && (newFlashCode <= TEMPpty.flashMax)) {
			flashCodes.put(new Integer(page), new EEFlashCode(newFlashCode));
		} else {
			throw new TEMException("Attempted to set FLASH CODE out of range: " + newFlashCode);
		}
	}

	/** Only return the active page, if the page value is set */
	public final int getFlashCode() {
		return ((EEFlashCode) getFlashCode(getPage())).getFlashCode();
	}

	/** Get all color codes by page */
	public String getFlashCodes() {
		return getFlashCodes(null);
	}

	/** Get all color codes by page */
	public String getFlashCodes(final Integer activePage) {
		final StringBuffer flashCodeStr = new StringBuffer();

		for (int idxPage = 1; this.flashCodes != null && idxPage <= this.flashCodes.size(); idxPage++) {
			EEFlashCode eeFlashCode = (EEFlashCode) this.flashCodes.get(new Integer(idxPage));

			if (activePage != null && idxPage > activePage.intValue()) {
				// exit if the desired page already satisfied
				break;
			}

			// add page separator
			if (idxPage > 1) {
				flashCodeStr.append(getDefaultPageDelimiter());
			}

			flashCodeStr.append(eeFlashCode.getFlashCode());
		}

		return flashCodeStr.toString();
	}

	/** Only set the active page, if the page value is set */
	public final void setFlashCode(final int newFlashCode) throws TEMException {
		setFlashCode(getPage(), newFlashCode);
	}

	public void setFlashCode(final String flashCodes) throws TEMException {
		String[] pagesArr = flashCodes.split(getDefaultPageDelimiter(), -1);

		for (int i = 0; i < pagesArr.length; i++) {
			setFlashCode(i + 1, Integer.parseInt(pagesArr[i]));
		}
	}

	/** Handle multiple pages */
	public void setColorCode(final int page, final int index, final String colorCode) {
		EEColorCodes eeColorCodes = null;

		eeColorCodes = (EEColorCodes) this.colorCodes.get(new Integer(page));
		if (eeColorCodes == null) {
			eeColorCodes = new EEColorCodes();
		}

		switch (index) {
			case 1:
				eeColorCodes.setColorCode1(colorCode);
			break;
			case 2:
				eeColorCodes.setColorCode2(colorCode);
			break;
			case 3:
				eeColorCodes.setColorCode3(colorCode);
			break;
			case 4:
				eeColorCodes.setColorCode4(colorCode);
			break;
			case 5:
				eeColorCodes.setColorCode5(colorCode);
			break;
			case 6:
				eeColorCodes.setColorCode6(colorCode);
			break;
		}

		colorCodes.put(new Integer(page), eeColorCodes);
	}

	public void setColorCode(final String colorCodes) {
		setColorCodes(colorCodes);
	}

	public void setColorCodes(final String colorCodes) {
		String[] pagesArr = colorCodes.split(getDefaultPageDelimiter(), -1);

		for (int i = 0; i < pagesArr.length; i++) {
			String[] linesArr = pagesArr[i].split(getDefaultLineDelimiter(), -1);

			for (int j = 0; j < linesArr.length; j++) {
				setColorCode(i + 1, j + 1, linesArr[j]);
			}
		}
	}

	/** Handle multiple pages */
	public EEColorCodes getColorCode(final int page) {
		return (EEColorCodes) colorCodes.get(new Integer(page));
	}

	/** Get all color codes */
	public String getColorCodes() {
		return getColorCodes(null);
	}

	/** Get all color codes by page */
	public String getColorCodes(final Integer activePage) {
		final StringBuffer colorCodesStr = new StringBuffer();

		for (int idxPage = 1; this.colorCodes != null && idxPage <= this.colorCodes.size(); idxPage++) {
			EEColorCodes eeColorCodes = (EEColorCodes) getColorCode(idxPage);

			if (activePage != null && idxPage > activePage.intValue()) {
				// exit if the desired page already satisfied
				break;
			}

			// add page separator
			if (idxPage > 1) {
				colorCodesStr.append(getDefaultPageDelimiter());
			}

			if (eeColorCodes.getColorCode1() != null) {
				colorCodesStr.append(eeColorCodes.getColorCode1());
			}
			if (eeColorCodes.getColorCode2() != null) {
				colorCodesStr.append(getDefaultLineDelimiter()).append(eeColorCodes.getColorCode2());
			}
			if (eeColorCodes.getColorCode3() != null) {
				colorCodesStr.append(getDefaultLineDelimiter()).append(eeColorCodes.getColorCode3());
			}
			if (eeColorCodes.getColorCode4() != null) {
				colorCodesStr.append(getDefaultLineDelimiter()).append(eeColorCodes.getColorCode4());
			}
			if (eeColorCodes.getColorCode5() != null) {
				colorCodesStr.append(getDefaultLineDelimiter()).append(eeColorCodes.getColorCode5());
			}
			if (eeColorCodes.getColorCode6() != null) {
				colorCodesStr.append(getDefaultLineDelimiter()).append(eeColorCodes.getColorCode6());
			}
		}

		return colorCodesStr.toString();
	}

	/** Handle multiple pages */
	public EETemplate getTemplateId(final int page) {
		return ((EETemplate) templates.get(new Integer(page)));
	}

	/** Handle multiple pages */
	public void setTemplateId(final int page, String templateId) {
		templates.put(new Integer(page), new EETemplate(templateId));
	}

	/** Only return the active page, if the page value is set */
	public String getTemplateId() {
		return ((EETemplate) getTemplateId(getPage())).getTemplateId();
	}

	/** Only set the active page, if the page value is set */
	public void setTemplateId(String templateId) {
		setTemplateId(getPage(), templateId);
	}

	public void setTemplates(final String templates) throws TEMException {
		String[] pagesArr = templates.split(getDefaultPageDelimiter(), -1);

		for (int i = 0; i < pagesArr.length; i++) {
			setTemplateId(i + 1, pagesArr[i]);
		}
	}

	/** Get all templates page */
	public String getTemplates() {
		return getTemplates(null);
	}

	/** Get all templates by page */
	public String getTemplates(final Integer activePage) {
		final StringBuffer templatesStr = new StringBuffer();

		for (int idxPage = 1; this.templates != null && idxPage <= this.templates.size(); idxPage++) {
			EETemplate eeTemplate = getTemplateId(idxPage);

			if (activePage != null && idxPage > activePage.intValue()) {
				// exit if the desired page already satisfied
				break;
			}

			// add page separator
			if (idxPage > 1) {
				templatesStr.append(getDefaultPageDelimiter());
			}

			templatesStr.append(eeTemplate.getTemplateId());
		}

		return templatesStr.toString();
	}

	/** Not applicable with multiple pages */
	public int getMsgPriority() {
		return msgPriority;
	}

	/** Not applicable with multiple pages */
	public void setMsgPriority(int msgPriority) {
		this.msgPriority = msgPriority;
	}

	/** Handle multiple pages */
	public EEToggleDuration getToggleDuration(final int page) {
		return ((EEToggleDuration) toggleDurations.get(new Integer(page)));
	}

	/** Handle multiple pages */
	public void setToggleDuration(final int page, final String toggleDuration) {
		toggleDurations.put(new Integer(page), new EEToggleDuration(toggleDuration));
	}

	/** Only return the active page, if the page value is set */
	public String getToggleDuration() {
		return ((EEToggleDuration) getToggleDuration(getPage())).getToggleDuration();
	}

	/** Only set the active page, if the page value is set */
	public void setToggleDuration(final String toggleDuration) {
		setToggleDuration(getPage(), toggleDuration);
	}

	public void setToggleDurations(final String toggleDurations) throws TEMException {
		String[] pagesArr = toggleDurations.split(getDefaultPageDelimiter(), -1);

		for (int i = 0; i < pagesArr.length; i++) {
			setToggleDuration(i + 1, pagesArr[i]);
		}
	}

	/** Get all toggle duration page */
	public String getToggleDurations() {
		return getToggleDurations(null);
	}

	/** Get all toggle duration by page */
	public String getToggleDurations(final Integer activePage) {
		final StringBuffer toggleDurationStr = new StringBuffer();

		for (int idxPage = 1; this.toggleDurations != null && idxPage <= this.toggleDurations.size(); idxPage++) {
			EEToggleDuration eeToggleDuration = getToggleDuration(idxPage);

			if (activePage != null && idxPage > activePage.intValue()) {
				// exit if the desired page already satisfied
				break;
			}

			// add page separator
			if (idxPage > 1) {
				toggleDurationStr.append(getDefaultPageDelimiter());
			}

			toggleDurationStr.append(eeToggleDuration.getToggleDuration());
		}

		return toggleDurationStr.toString();
	}

	// public String getToggleDuration2() {
	// return ((EEToggleDuration) getToggleDuration(2)).getToggleDuration();
	// }
	//
	// public void setToggleDuration2(String toggleDuration2) {
	// this.toggleDuration2 = toggleDuration2;
	// }

	/**
	 * Checks the message lines/characters length
	 * 
	 * @param newMsg
	 *            - the message
	 * @throws TEMException
	 *             if the message exceeded the length
	 */
	public abstract void setMsg(final String newMsg) throws TEMException;

	/** Set message and stored in multiple pages */
	public void setMessage(final String message) {
		String[] pagesArr = message.split(getDefaultPageDelimiter(), -1);

		for (int i = 0; i < pagesArr.length; i++) {
			String[] linesArr = pagesArr[i].split(getDefaultLineDelimiter(), -1);

			for (int j = 0; j < linesArr.length; j++) {
				setLine(i + 1, j + 1, linesArr[j]);
			}
		}
	}

	/**
	 * Get all messsages
	 */
	public String getMessage() {
		return getMessage(null);
	}

	/** Get messages by page */
	public String getMessage(final Integer activePage) {
		final StringBuffer msgBuffer = new StringBuffer();

		for (int idxPage = 1; lines != null && idxPage <= lines.size(); idxPage++) {
			EELines eeLines = (EELines) getLine(idxPage);

			if (activePage != null && idxPage > activePage.intValue()) {
				// exit if the desired page already satisfied
				break;
			}

			if (idxPage > 1) {
				msgBuffer.append(getDefaultPageDelimiter());
			}

			if (eeLines.getLine1() != null) {
				msgBuffer.append(eeLines.getLine1());
			}
			if (eeLines.getLine2() != null) {
				msgBuffer.append(getDefaultLineDelimiter()).append(eeLines.getLine2());
			}
			if (eeLines.getLine3() != null) {
				msgBuffer.append(getDefaultLineDelimiter()).append(eeLines.getLine3());
			}
			if (eeLines.getLine4() != null) {
				msgBuffer.append(getDefaultLineDelimiter()).append(eeLines.getLine4());
			}
			if (eeLines.getLine5() != null) {
				msgBuffer.append(getDefaultLineDelimiter()).append(eeLines.getLine5());
			}
			if (eeLines.getLine6() != null) {
				msgBuffer.append(getDefaultLineDelimiter()).append(eeLines.getLine6());
			}
		}

		return msgBuffer.toString();
	}

	/*private final void setPicCode(final int newpicCode, int idx) throws TEMException {
		if ((newpicCode >= getPicCodeMin()) && (newpicCode <= getPicCodeMax())) {
			final String strNewPicCode = String.valueOf(newpicCode);

			switch (idx) {
				case 1:
					this.picCode = newpicCode;
					setPicCode(strNewPicCode);
				break;
				case 2:
					this.picCode2 = newpicCode;
					setPicCode2(strNewPicCode);
				break;
				case 3:
					this.picCode3 = newpicCode;
					setPicCode3(strNewPicCode);
				break;
				case 4:
					this.picCode4 = newpicCode;
					setPicCode4(strNewPicCode);
				break;
				case 5:
					this.picCode5 = newpicCode;
					setPicCode5(strNewPicCode);
				break;
			}
		} else {
			// TODO: Suharman Commented first
			// throw new TEMException("Attempted to set PICCODE out of range: " + newpicCode);
		}
	}

	private final void setPicCodeTog(final int newpicCode, int idx) throws TEMException {
		if ((newpicCode >= getPicCodeMin()) && (newpicCode <= getPicCodeMax())) {
			final String strNewPicCode = String.valueOf(newpicCode);

			switch (idx) {
				case 1:
					this.picCodeTog = newpicCode;
					setPicCodeTog(strNewPicCode);
				case 2:
					this.picCode2Tog = newpicCode;
					setPicCode2Tog(strNewPicCode);
				break;
				case 3:
					this.picCode3Tog = newpicCode;
					setPicCode3Tog(strNewPicCode);
				break;
				case 4:
					this.picCode4Tog = newpicCode;
					setPicCode4Tog(strNewPicCode);
				break;
				case 5:
					this.picCode5Tog = newpicCode;
					setPicCode5Tog(strNewPicCode);
				break;
			}
		} else {
			throw new TEMException("Attempted to set PICCODE Toggle out of range: " + newpicCode);
		}
	}*/

	public final int getPicCode() {
		return getPicCode(getPage());
	}

	/** Get picto 1 */
	public final int getPicCode(final int page) {
		if (this.pictoCodes.get(new Integer(page)) == null) {
			return -1;
		}

		return ((EEPictoCodes) this.pictoCodes.get(new Integer(page))).getPicCode1();
	}

	/** Get picto 2 */
	public final int getPicCode2(final int page) {
		return ((EEPictoCodes) this.pictoCodes.get(new Integer(page))).getPicCode2();
	}

	/** Get picto 3 */
	public final int getPicCode3(final int page) {
		return ((EEPictoCodes) this.pictoCodes.get(new Integer(page))).getPicCode3();
	}

	/** Get picto 4 */
	public final int getPicCode4(final int page) {
		return ((EEPictoCodes) this.pictoCodes.get(new Integer(page))).getPicCode4();
	}

	/** Get picto 5 */
	public final int getPicCode5(final int page) {
		return ((EEPictoCodes) this.pictoCodes.get(new Integer(page))).getPicCode5();
	}

	public void setPicCodes(final String newPictoCodes) throws TEMException {
		String[] pagesArr = newPictoCodes.split(getDefaultPageDelimiter(), -1);

		for (int i = 0; i < pagesArr.length; i++) {
			String[] linesArr = pagesArr[i].split(getDefaultLineDelimiter(), -1);

			for (int j = 0; j < linesArr.length; j++) {
				setPicCode(i + 1, j + 1, linesArr[j]);
			}
		}
	}

	/** Handle multiple pages */
	public final void setPicCode(final int page, final int index, final String newpicCode) throws TEMException {
		EEPictoCodes eePictoCodes = null;

		eePictoCodes = (EEPictoCodes) pictoCodes.get(new Integer(page));
		if (eePictoCodes == null) {
			eePictoCodes = new EEPictoCodes();
		}

		switch (index) {
			case 1:
				eePictoCodes.setPicCode1(newpicCode);
			break;
			case 2:
				eePictoCodes.setPicCode2(newpicCode);
			break;
			case 3:
				eePictoCodes.setPicCode3(newpicCode);
			break;
			case 4:
				eePictoCodes.setPicCode4(newpicCode);
			break;
			case 5:
				eePictoCodes.setPicCode5(newpicCode);
			break;
		}

		pictoCodes.put(new Integer(page), eePictoCodes);
	}

	/** Set picto 1 to active page */
	public final void setPicCode(final int newpicCode) throws TEMException {
		setPicCode(getPage(), 1, String.valueOf(newpicCode));
	}

	/** Set picto 2 to active page */
	public final void setPicCode2(final int newpicCode) throws TEMException {
		setPicCode(getPage(), 2, String.valueOf(newpicCode));
	}

	/** Set picto 3 to active page */
	public final void setPicCode3(final int newpicCode) throws TEMException {
		setPicCode(getPage(), 3, String.valueOf(newpicCode));
	}

	/** Set picto 4 to active page */
	public final void setPicCode4(final int newpicCode) throws TEMException {
		setPicCode(getPage(), 4, String.valueOf(newpicCode));
	}

	/** Set picto 5 to active page */
	public final void setPicCode5(final int newpicCode) throws TEMException {
		setPicCode(getPage(), 5, String.valueOf(newpicCode));
	}

	/** Set picto 1 to active page */
	public final void setPicCode(final String newpicCode) throws TEMException {
		setPicCode(getPage(), 1, newpicCode);
	}

	/** Set picto 2 to active page */
	public final void setPicCode2(final String newpicCode) throws TEMException {
		setPicCode(getPage(), 2, newpicCode);
	}

	/** Set picto 3 to active page */
	public final void setPicCode3(final String newpicCode) throws TEMException {
		setPicCode(getPage(), 3, newpicCode);
	}

	/** Set picto 4 to active page */
	public final void setPicCode4(final String newpicCode) throws TEMException {
		setPicCode(getPage(), 4, newpicCode);
	}

	/** Set picto 5 to active page */
	public final void setPicCode5(final String newpicCode) throws TEMException {
		setPicCode(getPage(), 5, newpicCode);
	}

	public final String getStrPicCode() {
		return String.valueOf(getPicCode(getPage()));
	}

	public final String getStrPicCode2() {
		return String.valueOf(getPicCode2(getPage()));
	}

	public final String getStrPicCode3() {
		return String.valueOf(getPicCode3(getPage()));
	}

	public final String getStrPicCode4() {
		return String.valueOf(getPicCode4(getPage()));
	}

	public final String getStrPicCode5() {
		return String.valueOf(getPicCode5(getPage()));
	}

	/** Set picto 1 to second page, use setPicCode(final String newpicCode) instead */
	public final void setPicCodeTog(final int newpicCode) throws TEMException {
		setPicCode(2, 1, String.valueOf(newpicCode));
	}

	/** Set picto 2 to second page, use setPicCode(final String newpicCode) instead */
	public final void setPicCode2Tog(final int newpicCode) throws TEMException {
		setPicCode(2, 2, String.valueOf(newpicCode));
	}

	/** Set picto 3 to second page, use setPicCode(final String newpicCode) instead */
	public final void setPicCode3Tog(final int newpicCode) throws TEMException {
		setPicCode(2, 3, String.valueOf(newpicCode));
	}

	/** Set picto 4 to second page, use setPicCode(final String newpicCode) instead */
	public final void setPicCode4Tog(final int newpicCode) throws TEMException {
		setPicCode(2, 4, String.valueOf(newpicCode));
	}

	/** Set picto 5 to second page, use setPicCode(final String newpicCode) instead */
	public final void setPicCode5Tog(final int newpicCode) throws TEMException {
		setPicCode(2, 5, String.valueOf(newpicCode));
	}

	/** Set picto 1 to second page, use setPicCode(final String newpicCode) instead */
	public final void setPicCodeTog(final String newpicCode) throws TEMException {
		setPicCode(2, 1, newpicCode);
	}

	/** Set picto 2 to second page, use setPicCode(final String newpicCode) instead */
	public final void setPicCode2Tog(final String newpicCode) throws TEMException {
		setPicCode(2, 2, newpicCode);
	}

	/** Set picto 3 to second page, use setPicCode(final String newpicCode) instead */
	public final void setPicCode3Tog(final String newpicCode) throws TEMException {
		setPicCode(2, 3, newpicCode);
	}

	/** Set picto 4 to second page, use setPicCode(final String newpicCode) instead */
	public final void setPicCode4Tog(final String newpicCode) throws TEMException {
		setPicCode(2, 4, newpicCode);
	}

	/** Set picto 5 to second page, use setPicCode(final String newpicCode) instead */
	public final void setPicCode5Tog(final String newpicCode) throws TEMException {
		setPicCode(2, 5, newpicCode);
	}

	/** Get picto 1 from second page */
	public final String getStrPicCodeTog() {
		return String.valueOf(getPicCode(2));
	}

	/** Get picto 2 from second page */
	public final String getStrPicCode2Tog() {
		return String.valueOf(getPicCode(2));
	}

	/** Get picto 3 from second page */
	public final String getStrPicCode3Tog() {
		return String.valueOf(getPicCode(2));
	}

	/** Get picto 4 from second page */
	public final String getStrPicCode4Tog() {
		return String.valueOf(getPicCode(2));
	}

	/** Get picto 5 from second page */
	public final String getStrPicCode5Tog() {
		return String.valueOf(getPicCode(2));
	}

	/** Handle multiple pages */
	public final void setLine(final int page, final int index, final String line) {
		EELines eeLines = null;

		eeLines = (EELines) lines.get(new Integer(page));
		if (eeLines == null) {
			eeLines = new EELines();
		}

		switch (index) {
			case 1:
				eeLines.setLine1(line);
			break;
			case 2:
				eeLines.setLine2(line);
			break;
			case 3:
				eeLines.setLine3(line);
			break;
			case 4:
				eeLines.setLine4(line);
			break;
			case 5:
				eeLines.setLine5(line);
			break;
			case 6:
				eeLines.setLine6(line);
			break;
		}

		lines.put(new Integer(page), eeLines);
	}

	/** Handle multiple pages */
	public EELines getLine(final int page) {
		return (EELines) lines.get(new Integer(page));
	}

	/**
	 * Get combined pictograph codes
	 * 
	 * @return combined pictograph codes
	 */
	protected final String getAllStrPicCodes() {
		return getAllStrPicCodes(null);
	}

	/**
	 * Get combined pictograph codes by page
	 * 
	 * @return combined pictograph codes
	 */
	protected final String getAllStrPicCodes(final Integer activePage) {
		final StringBuffer strPics = new StringBuffer();
		// final StringBuffer strTogglePics = new StringBuffer();

		for (int idxPage = 1; this.pictoCodes != null && idxPage <= this.pictoCodes.size(); idxPage++) {
			EEPictoCodes eePictoCodes = (EEPictoCodes) this.pictoCodes.get(new Integer(idxPage));

			if (activePage != null && idxPage > activePage.intValue()) {
				// exit if the desired page already satisfied
				break;
			}

			// add page separator
			if (idxPage > 1) {
				strPics.append(getDefaultPageDelimiter());
			}

			if (!StringUtils.isEmpty(eePictoCodes.getStrPicCode1())
					&& Integer.parseInt(eePictoCodes.getStrPicCode1()) > 0) {
				strPics.append(eePictoCodes.getStrPicCode1());
			}

			if (!StringUtils.isEmpty(eePictoCodes.getStrPicCode2())
					&& Integer.parseInt(eePictoCodes.getStrPicCode2()) > 0) {
				if (strPics.toString().trim().length() > 0) {
					strPics.append(getDefaultSplitDelimiter());
				}

				strPics.append(eePictoCodes.getStrPicCode2());
			}

			if (!StringUtils.isEmpty(eePictoCodes.getStrPicCode3())
					&& Integer.parseInt(eePictoCodes.getStrPicCode3()) > 0) {
				if (strPics.toString().trim().length() > 0) {
					strPics.append(getDefaultSplitDelimiter());
				}

				strPics.append(eePictoCodes.getStrPicCode3());
			}

			if (!StringUtils.isEmpty(eePictoCodes.getStrPicCode4())
					&& Integer.parseInt(eePictoCodes.getStrPicCode4()) > 0) {
				if (strPics.toString().trim().length() > 0) {
					strPics.append(getDefaultSplitDelimiter());
				}

				strPics.append(eePictoCodes.getStrPicCode4());
			}

			if (!StringUtils.isEmpty(eePictoCodes.getStrPicCode5())
					&& Integer.parseInt(eePictoCodes.getStrPicCode5()) > 0) {
				if (strPics.toString().trim().length() > 0) {
					strPics.append(getDefaultSplitDelimiter());
				}

				strPics.append(eePictoCodes.getStrPicCode5());
			}
		}

		return strPics.toString();
	}

	/**
	 * Get combined pictograph codes for IW
	 * 
	 * @return combined pictograph codes for IW
	 */
	protected final String getAllStrPicCodesIWFormat() {
		final StringBuffer strPics = new StringBuffer();
		// Page 1, Picto 1
		if (!StringUtils.isEmpty(getStrPicCode()) && Integer.parseInt(getStrPicCode()) > 0) {
			strPics.append(getStrPicCode());
		} else {
			strPics.append("0");
		}

		// Page 1, Picto 2
		strPics.append(getDefaultSplitDelimiter());
		if (!StringUtils.isEmpty(getStrPicCode2()) && Integer.parseInt(getStrPicCode2()) > 0) {
			strPics.append(getStrPicCode2());
		} else {
			strPics.append("0");
		}

		// Page 1, Picto 3
		strPics.append(getDefaultSplitDelimiter());
		if (!StringUtils.isEmpty(getStrPicCode3()) && Integer.parseInt(getStrPicCode3()) > 0) {
			strPics.append(getStrPicCode3());
		} else {
			strPics.append("0");
		}

		// Page 1, Picto 4
		strPics.append(getDefaultSplitDelimiter());
		if (!StringUtils.isEmpty(getStrPicCode4()) && Integer.parseInt(getStrPicCode4()) > 0) {
			strPics.append(getStrPicCode4());
		} else {
			strPics.append("0");
		}

		// Page 1, Picto 5
		strPics.append(getDefaultSplitDelimiter());
		if (!StringUtils.isEmpty(getStrPicCode5()) && Integer.parseInt(getStrPicCode5()) > 0) {
			strPics.append(getStrPicCode5());
		} else {
			strPics.append("0");
		}

		// Page 2
		if (!StringUtils.isEmpty(getStrPicCodeTog()) && Integer.parseInt(getStrPicCodeTog()) > 0
				|| !StringUtils.isEmpty(getStrPicCode2Tog()) && Integer.parseInt(getStrPicCode2Tog()) > 0
				|| !StringUtils.isEmpty(getStrPicCode3Tog()) && Integer.parseInt(getStrPicCode3Tog()) > 0
				|| !StringUtils.isEmpty(getStrPicCode4Tog()) && Integer.parseInt(getStrPicCode4Tog()) > 0
				|| !StringUtils.isEmpty(getStrPicCode5Tog()) && Integer.parseInt(getStrPicCode5Tog()) > 0) {
			strPics.append(getDefaultPageDelimiter());

			// Page 2, Picto 1
			if (!StringUtils.isEmpty(getStrPicCodeTog()) && Integer.parseInt(getStrPicCodeTog()) > 0) {
				strPics.append(getStrPicCodeTog());
			} else {
				strPics.append("0");
			}

			// Page 2, Picto 2
			strPics.append(getDefaultSplitDelimiter());
			if (!StringUtils.isEmpty(getStrPicCode2Tog()) && Integer.parseInt(getStrPicCode2Tog()) > 0) {
				strPics.append(getStrPicCode2Tog());
			} else {
				strPics.append("0");
			}

			// Page 2, Picto 3
			strPics.append(getDefaultSplitDelimiter());
			if (!StringUtils.isEmpty(getStrPicCode3Tog()) && Integer.parseInt(getStrPicCode3Tog()) > 0) {
				strPics.append(getStrPicCode3Tog());
			} else {
				strPics.append("0");
			}

			// Page 2, Picto 4
			strPics.append(getDefaultSplitDelimiter());
			if (!StringUtils.isEmpty(getStrPicCode4Tog()) && Integer.parseInt(getStrPicCode4Tog()) > 0) {
				strPics.append(getStrPicCode4Tog());
			} else {
				strPics.append("0");
			}

			// Page 2, Picto 5
			strPics.append(getDefaultSplitDelimiter());
			if (!StringUtils.isEmpty(getStrPicCode5Tog()) && Integer.parseInt(getStrPicCode5Tog()) > 0) {
				strPics.append(getStrPicCode5Tog());
			} else {
				strPics.append("0");
			}
		}

		return strPics.toString();
	}

	/**
	 * Set 4 lines messages (toggle)
	 */
	protected final String setFourLinesMsg(final String line1, final String line1A, final String line2,
			final String line2A, final String line3, final String line3A, final String line4, final String line4A)
			throws TEMException {

		final StringBuffer msgBuffer = new StringBuffer();
		msgBuffer.append(setSixLinesMsg(line1, line1A, line2, line2A, line3, line3A, line4, line4A, null, null, null,
				null));

		return msgBuffer.toString();
	}

	/**
	 * Set 2 line messages (toggles)
	 */
	protected final String setTwoLinesMsg(final String line1, final String line1A, final String line2,
			final String line2A) throws TEMException {

		final StringBuffer msgBuffer = new StringBuffer();
		msgBuffer.append(setFourLinesMsg(line1, line1A, line2, line2A, null, null, null, null));

		return msgBuffer.toString();
	}

	/**
	 * Set 6 line messages (toggles)
	 */
	protected final String setSixLinesMsg(final String line1, final String line1A, final String line2,
			final String line2A, final String line3, final String line3A, final String line4, final String line4A,
			final String line5, final String line5A, final String line6, final String line6A) throws TEMException {

		// The reason why we only validate null is maybe in TEM for certain line is blank as a gap.

		setLine(1, 1, line1);
		setLine(1, 2, line2);
		setLine(1, 3, line3);
		setLine(1, 4, line4);
		setLine(1, 5, line5);
		setLine(1, 6, line6);

		setLine(2, 1, line1);
		setLine(2, 2, line2);
		setLine(2, 3, line3);
		setLine(2, 4, line4);
		setLine(2, 5, line5);
		setLine(2, 6, line6);

		return getMessage();
	}

	public String getCommandListNoDelay() {
		final StringBuffer cmd = new StringBuffer();
		final String delim = getDefaultTokenDelimiter();
		final String pageDelim = getDefaultPageDelimiter();

		if (StringUtils.isEmpty(getToggleDuration())) {
			// set default the toggle duration
			setToggleDuration(TEMPpty.defaultEEToggleDuration);
		}

		cmd.append((getDisplayMode() != null) ? getDisplayMode() : "0").append(delim);
		cmd.append((getToggleMode() != null) ? getToggleMode() : "0").append(delim);
		cmd.append(getMsgPriority()).append(delim);

		if ("603".equalsIgnoreCase(getTemplateId()) || "803".equalsIgnoreCase(getTemplateId())) {
			cmd.append(getFlashCode()).append(delim);
			cmd.append(getTemplateId()).append(delim);
			cmd.append(getToggleDuration()).append(delim);

			// only interested with the first page
			cmd.append(getAllStrPicCodes(new Integer(1))).append(delim);
			cmd.append(getColorCodes(new Integer(1))).append(delim);
			cmd.append(getMessage(new Integer(1)));

			// if (getAllStrPicCodes().contains(pageDelim)) {
			// String[] picList = getAllStrPicCodes().split(pageDelim, -1);
			// cmd.append(picList[0]).append(delim);
			// } else {
			// cmd.append(getAllStrPicCodes()).append(delim);
			// }

			// merge the pages for color code
			// if (getColorCodes().contains(pageDelim)) {
			// String[] colorList = getColorCodes().split(pageDelim, -1);
			// cmd.append(colorList[0]).append(delim);
			// } else {
			// cmd.append(getColorCode()).append(delim);
			// }

			// merge the pages for message
			// if (getMessage().contains(pageDelim)) {
			// String[] msgList = getMessage().split(pageDelim, -1);
			// cmd.append(msgList[0]);
			// } else {
			// cmd.append(getMessage());
			// }
		} else {
			cmd.append(getFlashCodes());

			// Duplicate the flash code with the number of pages in a message
			if (this.flashCodes.size() < lines.size()) {
				for (int i = 1; i <= (lines.size() - this.flashCodes.size()); i++) {
					cmd.append(pageDelim).append(getFlashCodes());
				}
			}
			cmd.append(delim);

			cmd.append(getTemplates());

			// Duplicate the templates with the number of pages in a message
			if (this.templates.size() < lines.size()) {
				for (int i = 1; i <= (lines.size() - this.templates.size()); i++) {
					cmd.append(pageDelim).append(getTemplates());
				}
			}
			cmd.append(delim);

			cmd.append(getToggleDurations());

			// Duplicate the toggle durations with the number of pages in a message
			if (this.toggleDurations.size() < lines.size()) {
				for (int i = 1; i <= (lines.size() - this.toggleDurations.size()); i++) {
					cmd.append(pageDelim).append(getToggleDurations());
				}
			}
			cmd.append(delim);

			cmd.append(getAllStrPicCodes()).append(delim);
			cmd.append(getColorCodes()).append(delim);
			cmd.append(getMessage());
		}

		/*
		
		else if (getAllStrPicCodes().contains(pageDelim) || getColorCode().contains(pageDelim)
				|| getMessage().contains(pageDelim)) {
			String[] picList = getAllStrPicCodes().split(pageDelim, -1);
			String[] colorList = getColorCode().split(pageDelim, -1);
			String[] msgList = getMessage().split(pageDelim, -1);

			if (picList.length > 2 || colorList.length > 2 || msgList.length > 2) {
				LOG.warn("Unhandled page count. Default message formatter will be used. PicList - ["
						+ getAllStrPicCodes() + "], ColorList - [" + getColorCode() + "], MsgList - [" + getMessage()
						+ "].");

				cmd.append(getFlashCode()).append(delim);
				cmd.append(getTemplateId()).append(delim);
				cmd.append(getToggleDuration()).append(delim);
				cmd.append(getAllStrPicCodes()).append(delim);
				cmd.append(getColorCode()).append(delim);
				cmd.append(getMessage());
			} else {
				// Duplicate the flash code
				cmd.append(getFlashCode()).append(pageDelim);
				cmd.append(getFlashCode()).append(delim);

				// Duplicate the template id
				cmd.append(getTemplateId()).append(pageDelim);
				cmd.append(getTemplateId()).append(delim);

				// Toggle Duration
				cmd.append(getToggleDuration()).append(pageDelim);
				if (StringUtils.isEmpty(getToggleDuration2())) {
					setToggleDuration2(getToggleDuration());
				}

				cmd.append(getToggleDuration2()).append(delim);

				if (picList.length == 1) {
					cmd.append(getAllStrPicCodes()).append(pageDelim);
				}

				cmd.append(getAllStrPicCodes()).append(delim);

				if (colorList.length == 1) {
					cmd.append(getColorCode()).append(pageDelim);
				}

				cmd.append(getColorCode()).append(delim);

				if (msgList.length == 1) {
					cmd.append(getMessage()).append(pageDelim);
				}

				cmd.append(getMessage());
			}
		} else {
			cmd.append(getFlashCode()).append(delim);
			cmd.append(getTemplateId()).append(delim);
			cmd.append(getToggleDuration()).append(delim);
			cmd.append(getAllStrPicCodes()).append(delim);
			cmd.append(getColorCode()).append(delim);
			cmd.append(getMessage());
		}*/

		return cmd.toString();
	}

	public String getCommandList() {
		final StringBuffer cmd = new StringBuffer();

		cmd.append(getCommandListNoDelay());
		cmd.append(getDefaultTokenDelimiter()).append(getDelay());

		return cmd.toString();
	}

	/** Patch to replace two caret concatenated with a space in between */
	protected final String replaceCaretInMsg(final String string) {
		return string.replace(getDefaultTokenDelimiter() + getDefaultTokenDelimiter(),
				getDefaultTokenDelimiter() + " " + getDefaultTokenDelimiter()).replace(
				getDefaultTokenDelimiter() + getDefaultTokenDelimiter(),
				getDefaultTokenDelimiter() + " " + getDefaultTokenDelimiter());
	}
	
	protected final String formatForTokenizer(final String source, final String delimiter, final String filler) {
		try {
			if (source != null && source.length() > 0) {
				String formatted = source;
				// prefix the message with filler if the message starts with the delimiter
				if (formatted.substring(0, delimiter.length()).compareToIgnoreCase(delimiter) == 0) {
					formatted = filler + formatted;
				}
				
				// append the message with filler if the message ends with the delimiter
				if (formatted.length() >= delimiter.length()
						&& formatted.substring(formatted.length() - delimiter.length(), formatted.length()).compareToIgnoreCase(delimiter) == 0) {
					formatted = formatted + filler;
				}
				
				// insert space between two consecutive delimiters, so that the StringTokenizer can parse the message correctly
				formatted = StringUtil.replace(formatted,
						delimiter+delimiter,
						delimiter+filler+delimiter);
				
				// scan through formatted string, in case there are more than two consecutive delimiters in source.
				formatted = StringUtil.replace(formatted,
						delimiter+delimiter,
						delimiter+filler+delimiter);
				return formatted;
			} else {
				return "";
			}
		} catch (final Exception e) {
			LOG.error("Exception on formatForTokenizer(): " + e.getMessage());
			return source;
		}
	}
}
