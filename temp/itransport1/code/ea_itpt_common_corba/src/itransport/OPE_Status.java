package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::OPE_Status
 * <li> <b>Repository Id</b> IDL:itransport/OPE_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct OPE_Status {
  ...
};
 * </pre>
 */
public final class OPE_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String equipID;
  
  public java.lang.String opeValue;
  
  public long detectTime;
  
  public byte zoneId;
  
  public int unique_id;

  public OPE_Status () {
    equipID = "";
    opeValue = "";
  }

  public OPE_Status (final java.lang.String equipID, 
                     final java.lang.String opeValue, 
                     final long detectTime, 
                     final byte zoneId, 
                     final int unique_id) {
    this.equipID = equipID;
    this.opeValue = opeValue;
    this.detectTime = detectTime;
    this.zoneId = zoneId;
    this.unique_id = unique_id;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.OPE_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String equipID=");
    _ret.append(equipID != null?'\"' + equipID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String opeValue=");
    _ret.append(opeValue != null?'\"' + opeValue + '\"':null);
    _ret.append(",\n");
    _ret.append("long detectTime=");
    _ret.append(detectTime);
    _ret.append(",\n");
    _ret.append("byte zoneId=");
    _ret.append(zoneId);
    _ret.append(",\n");
    _ret.append("int unique_id=");
    _ret.append(unique_id);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.OPE_Status) {
      final itransport.OPE_Status obj = (itransport.OPE_Status)o;
      boolean res = true;
      do {
        res = this.equipID == obj.equipID ||
         (this.equipID != null && obj.equipID != null && this.equipID.equals(obj.equipID));
        if (!res) break;
        res = this.opeValue == obj.opeValue ||
         (this.opeValue != null && obj.opeValue != null && this.opeValue.equals(obj.opeValue));
        if (!res) break;
        res = this.detectTime == obj.detectTime;
        if (!res) break;
        res = this.zoneId == obj.zoneId;
        if (!res) break;
        res = this.unique_id == obj.unique_id;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
