package itransport.tem.common.emas.eevms;

import java.io.Serializable;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.ime.TEMException;

public final class EEPictoCodes implements Serializable {
	private static final Log LOG = LogFactory.getLog(EEPictoCodes.class);

	/** Picto A **/
	private int picCode1 = 0;
	/** Picto B **/
	private int picCode2 = 0;
	/** Picto C **/
	private int picCode3 = 0;
	/** Picto D **/
	private int picCode4 = 0;
	/** Picto E **/
	private int picCode5 = 0;

	public final void setPicCode1(final int picCode) throws TEMException {
		this.picCode1 = picCode;
	}

	public final void setPicCode2(final int picCode) throws TEMException {
		this.picCode2 = picCode;
	}

	public final void setPicCode3(final int picCode) throws TEMException {
		this.picCode3 = picCode;
	}

	public final void setPicCode4(final int picCode) throws TEMException {
		this.picCode4 = picCode;
	}

	public final void setPicCode5(final int picCode) throws TEMException {
		this.picCode5 = picCode;
	}

	public final void setPicCode1(final String picCode) throws TEMException {
		this.picCode1 = getIntValueFromString(picCode);
	}

	public final void setPicCode2(final String picCode) throws TEMException {
		this.picCode2 = getIntValueFromString(picCode);
	}

	public final void setPicCode3(final String picCode) throws TEMException {
		this.picCode3 = getIntValueFromString(picCode);
	}

	public final void setPicCode4(final String picCode) throws TEMException {
		this.picCode4 = getIntValueFromString(picCode);
	}

	public final void setPicCode5(final String picCode) throws TEMException {
		this.picCode5 = getIntValueFromString(picCode);
	}

	public final int getPicCode1() {
		return this.picCode1;
	}

	public final int getPicCode2() {
		return this.picCode2;
	}

	public final int getPicCode3() {
		return this.picCode3;
	}

	public final int getPicCode4() {
		return this.picCode4;
	}

	public final int getPicCode5() {
		return this.picCode5;
	}

	public final String getStrPicCode1() {
		return String.valueOf(this.picCode1);
	}

	public final String getStrPicCode2() {
		return String.valueOf(this.picCode2);
	}

	public final String getStrPicCode3() {
		return String.valueOf(this.picCode3);
	}

	public final String getStrPicCode4() {
		return String.valueOf(this.picCode4);
	}

	public final String getStrPicCode5() {
		return String.valueOf(this.picCode5);
	}

	private int getIntValueFromString(final String value) {
		if (value == null || value.trim().length() <= 0) {
			return 0;
		}

		return Integer.parseInt(value);
	}
}
