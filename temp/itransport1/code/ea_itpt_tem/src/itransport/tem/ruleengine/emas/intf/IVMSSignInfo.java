package itransport.tem.ruleengine.emas.intf;

import itransport.tem.common.emas.intf.IVMSSign;

public interface IVMSSignInfo extends IVMSSign {

	public void setZoneType(final String ZoneType);

	public void setZoneTypeCode(final int ZoneTypeCode);

	public void setIndex(final int index);

	public void setKmMark(final float kmMark);

	public void setEventNo(final int eventNo);

	public String getZoneType();

	public int getZoneTypeCode();

	public int getIndex();

	public float getKmMark();

	public int getEventNo();
}
