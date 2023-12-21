package itransport.tim.diss.mysqlbean;

import java.sql.Timestamp;


/**
 * 
 * @author WangDa
 *
 */

public class FullGraphicVMSMsg
{

    private Timestamp mDate_;
    private String mEquipID_;
    private String mSystemID_;
    private String mEquipType_;
    private String mEwayName_;
    private byte[] mMsg_;

    public FullGraphicVMSMsg(Timestamp ts, String id, String sysid, String equiptype, String ewayname, byte[] msg)
    {
        mDate_ = ts;
        mEquipID_ = id;
        mSystemID_ = sysid;
        mEquipType_ = equiptype;
        mEwayName_ = ewayname;
        mMsg_ = msg;
    }
    
    public String getSystemID() {
		return mSystemID_;
	}
    
    public byte[] getMsg() {
		return mMsg_;
	}
    
    public Timestamp getDate() {
		return mDate_;
	}
    
    public String getEquipID() {
		return mEquipID_;
	}
    
    public String getEquipType() {
		return mEquipType_;
	}
    
    public String getEwayName() {
		return mEwayName_;
	}
}