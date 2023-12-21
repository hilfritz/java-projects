package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::STTrafficMeasure
 * <li> <b>Repository Id</b> IDL:itransport/STTrafficMeasure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct STTrafficMeasure {
  ...
};
 * </pre>
 */
public final class STTrafficMeasure implements org.omg.CORBA.portable.IDLEntity {
  
  public int LinkId;
  
  public long dateTime;
  
  public short laneID;
  
  public short averageSpeed;
  
  public float averageOccupancy;
  
  public short averageHeadway;
  
  public short totalVolumn;
  
  public short class1Volumn;
  
  public short class2Volumn;
  
  public short class3Volumn;
  
  public short class4Volumn;
  
  public short class5Volumn;
  
  public java.lang.String tunnelID;

  public STTrafficMeasure () {
    tunnelID = "";
  }

  public STTrafficMeasure (final int LinkId, 
                           final long dateTime, 
                           final short laneID, 
                           final short averageSpeed, 
                           final float averageOccupancy, 
                           final short averageHeadway, 
                           final short totalVolumn, 
                           final short class1Volumn, 
                           final short class2Volumn, 
                           final short class3Volumn, 
                           final short class4Volumn, 
                           final short class5Volumn, 
                           final java.lang.String tunnelID) {
    this.LinkId = LinkId;
    this.dateTime = dateTime;
    this.laneID = laneID;
    this.averageSpeed = averageSpeed;
    this.averageOccupancy = averageOccupancy;
    this.averageHeadway = averageHeadway;
    this.totalVolumn = totalVolumn;
    this.class1Volumn = class1Volumn;
    this.class2Volumn = class2Volumn;
    this.class3Volumn = class3Volumn;
    this.class4Volumn = class4Volumn;
    this.class5Volumn = class5Volumn;
    this.tunnelID = tunnelID;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.STTrafficMeasure {");
    _ret.append("\n");
    _ret.append("int LinkId=");
    _ret.append(LinkId);
    _ret.append(",\n");
    _ret.append("long dateTime=");
    _ret.append(dateTime);
    _ret.append(",\n");
    _ret.append("short laneID=");
    _ret.append(laneID);
    _ret.append(",\n");
    _ret.append("short averageSpeed=");
    _ret.append(averageSpeed);
    _ret.append(",\n");
    _ret.append("float averageOccupancy=");
    _ret.append(averageOccupancy);
    _ret.append(",\n");
    _ret.append("short averageHeadway=");
    _ret.append(averageHeadway);
    _ret.append(",\n");
    _ret.append("short totalVolumn=");
    _ret.append(totalVolumn);
    _ret.append(",\n");
    _ret.append("short class1Volumn=");
    _ret.append(class1Volumn);
    _ret.append(",\n");
    _ret.append("short class2Volumn=");
    _ret.append(class2Volumn);
    _ret.append(",\n");
    _ret.append("short class3Volumn=");
    _ret.append(class3Volumn);
    _ret.append(",\n");
    _ret.append("short class4Volumn=");
    _ret.append(class4Volumn);
    _ret.append(",\n");
    _ret.append("short class5Volumn=");
    _ret.append(class5Volumn);
    _ret.append(",\n");
    _ret.append("java.lang.String tunnelID=");
    _ret.append(tunnelID != null?'\"' + tunnelID + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.STTrafficMeasure) {
      final itransport.STTrafficMeasure obj = (itransport.STTrafficMeasure)o;
      boolean res = true;
      do {
        res = this.LinkId == obj.LinkId;
        if (!res) break;
        res = this.dateTime == obj.dateTime;
        if (!res) break;
        res = this.laneID == obj.laneID;
        if (!res) break;
        res = this.averageSpeed == obj.averageSpeed;
        if (!res) break;
        res = this.averageOccupancy == obj.averageOccupancy;
        if (!res) break;
        res = this.averageHeadway == obj.averageHeadway;
        if (!res) break;
        res = this.totalVolumn == obj.totalVolumn;
        if (!res) break;
        res = this.class1Volumn == obj.class1Volumn;
        if (!res) break;
        res = this.class2Volumn == obj.class2Volumn;
        if (!res) break;
        res = this.class3Volumn == obj.class3Volumn;
        if (!res) break;
        res = this.class4Volumn == obj.class4Volumn;
        if (!res) break;
        res = this.class5Volumn == obj.class5Volumn;
        if (!res) break;
        res = this.tunnelID == obj.tunnelID ||
         (this.tunnelID != null && obj.tunnelID != null && this.tunnelID.equals(obj.tunnelID));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
