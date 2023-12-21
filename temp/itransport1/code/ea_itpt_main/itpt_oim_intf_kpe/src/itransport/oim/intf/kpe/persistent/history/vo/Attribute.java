package itransport.oim.intf.kpe.persistent.history.vo;

/**
 * <p>Title: KPE Interface</p>
 * <p>Description: Handing of data transmission</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: ST Electronics(Info-Comm)</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class Attribute {
  private String equipID ;
  private long dateTime;
  private String attribute;
  private String attributeType;

  public void setEquipID(String _equipID) { this.equipID = _equipID; }
  public String getEquipID() { return this.equipID; }

  public void setDateTime(long _dateTime) { this.dateTime = _dateTime; }
  public long getDateTime(){ return this.dateTime; }

  public void setAttribute(String _attribute) { this.attribute = _attribute; }
  public String getAttribute() { return this.attribute; }

  public void setAttributeType(String _type) { this.attributeType = _type; }
  public String getAttributeType() { return this.attributeType; }
}