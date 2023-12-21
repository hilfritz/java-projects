package itransport.tem.ruleengine.emas.intf;

public interface ITIPSignInfo extends IVMSSignInfo {

	public void setShared(final boolean newShared);

	public void setAdjTIDType(final int isAdjTIDDisplayAftExitD);

	public void setEvtCloseToJointPointFlag(final int evtCloseToJointPoint);

	public void setWithinQ(final int isWithinQ);

	public int isWithinQ();

	public String getEntranceObjId();

	public void setEntranceObjId(final String entranceObjId);

	// is used to validate whether there is any alternative exit on EAC before the event
	public void setEACRefKmMark(final float kmMark);

	public float getEACRefKmMark();

	// set the Km mark of the CN/LR road, which affects the equipment, respect to Eway
	// is used to validate whether one CN/LR road is nearer to the equipment than another CN/LR road.
	public void setEwayCnRoadKmMark(final float kmMark);

	// get the distance from equipment to the CN/LR road which affects the equipment
	public float getDistFromCnRoad();
}
