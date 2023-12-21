package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LOSData
 * <li> <b>Repository Id</b> IDL:itransport/LOSData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LOSData {
  ...
};
 * </pre>
 */
public final class LOSData implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String equipID;
  
  public long detTime;
  
  public byte laneID;
  
  public byte laneType;
  
  public byte levelCode;

  public LOSData () {
    equipID = "";
  }

  public LOSData (final java.lang.String equipID, 
                  final long detTime, 
                  final byte laneID, 
                  final byte laneType, 
                  final byte levelCode) {
    this.equipID = equipID;
    this.detTime = detTime;
    this.laneID = laneID;
    this.laneType = laneType;
    this.levelCode = levelCode;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.LOSData {");
    _ret.append("\n");
    _ret.append("java.lang.String equipID=");
    _ret.append(equipID != null?'\"' + equipID + '\"':null);
    _ret.append(",\n");
    _ret.append("long detTime=");
    _ret.append(detTime);
    _ret.append(",\n");
    _ret.append("byte laneID=");
    _ret.append(laneID);
    _ret.append(",\n");
    _ret.append("byte laneType=");
    _ret.append(laneType);
    _ret.append(",\n");
    _ret.append("byte levelCode=");
    _ret.append(levelCode);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.LOSData) {
      final itransport.LOSData obj = (itransport.LOSData)o;
      boolean res = true;
      do {
        res = this.equipID == obj.equipID ||
         (this.equipID != null && obj.equipID != null && this.equipID.equals(obj.equipID));
        if (!res) break;
        res = this.detTime == obj.detTime;
        if (!res) break;
        res = this.laneID == obj.laneID;
        if (!res) break;
        res = this.laneType == obj.laneType;
        if (!res) break;
        res = this.levelCode == obj.levelCode;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
