package itransport.tmc.dataobject;

import java.io.Serializable;

public class TmcIrTypeMapping implements Serializable{
	private int	irType;
	private int	irSubType;
	private int	tmcEventCode;
	private int	tmcUpdateClass;
	private int	tmcEventCodeCancel;
	private int	tmcUpdateClassCancel;

	public TmcIrTypeMapping() {
	}

	public int getIrType() {
		return irType;
	}

	public void setIrType(int irType) {
		this.irType = irType;
	}

	public int getIrSubType() {
		return irSubType;
	}

	public void setIrSubType(int irSubType) {
		this.irSubType = irSubType;
	}

	public int getTmcEventCode() {
		return tmcEventCode;
	}

	public void setTmcEventCode(int tmcEventCode) {
		this.tmcEventCode = tmcEventCode;
	}

	public int getTmcUpdateClass() {
		return tmcUpdateClass;
	}

	public void setTmcUpdateClass(int tmcUpdateClass) {
		this.tmcUpdateClass = tmcUpdateClass;
	}

	public int getTmcEventCodeCancel() {
		return tmcEventCodeCancel;
	}

	public void setTmcEventCodeCancel(int tmcEventCodeCancel) {
		this.tmcEventCodeCancel = tmcEventCodeCancel;
	}

	public int getTmcUpdateClassCancel() {
		return tmcUpdateClassCancel;
	}

	public void setTmcUpdateClassCancel(int tmcUpdateClassCancel) {
		this.tmcUpdateClassCancel = tmcUpdateClassCancel;
	}
}
