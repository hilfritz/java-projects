package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EAAdjustedSpeedData
 * <li> <b>Repository Id</b> IDL:itransport/ea/EAAdjustedSpeedData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EAAdjustedSpeedData {
  ...
};
 * </pre>
 */
public final class EAAdjustedSpeedData implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String equipID;
  
  public int linkId;
  
  public short measureType;
  
  public float adjustedSpeed;
  
  public long timestamp;

  public EAAdjustedSpeedData () {
    equipID = "";
  }

  public EAAdjustedSpeedData (final java.lang.String equipID, 
                              final int linkId, 
                              final short measureType, 
                              final float adjustedSpeed, 
                              final long timestamp) {
    this.equipID = equipID;
    this.linkId = linkId;
    this.measureType = measureType;
    this.adjustedSpeed = adjustedSpeed;
    this.timestamp = timestamp;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.ea.EAAdjustedSpeedData {");
    _ret.append("\n");
    _ret.append("java.lang.String equipID=");
    _ret.append(equipID != null?'\"' + equipID + '\"':null);
    _ret.append(",\n");
    _ret.append("int linkId=");
    _ret.append(linkId);
    _ret.append(",\n");
    _ret.append("short measureType=");
    _ret.append(measureType);
    _ret.append(",\n");
    _ret.append("float adjustedSpeed=");
    _ret.append(adjustedSpeed);
    _ret.append(",\n");
    _ret.append("long timestamp=");
    _ret.append(timestamp);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.ea.EAAdjustedSpeedData) {
      final itransport.ea.EAAdjustedSpeedData obj = (itransport.ea.EAAdjustedSpeedData)o;
      boolean res = true;
      do {
        res = this.equipID == obj.equipID ||
         (this.equipID != null && obj.equipID != null && this.equipID.equals(obj.equipID));
        if (!res) break;
        res = this.linkId == obj.linkId;
        if (!res) break;
        res = this.measureType == obj.measureType;
        if (!res) break;
        res = this.adjustedSpeed == obj.adjustedSpeed;
        if (!res) break;
        res = this.timestamp == obj.timestamp;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
