package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::His_Equip_Status
 * <li> <b>Repository Id</b> IDL:itransport/His_Equip_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct His_Equip_Status {
  ...
};
 * </pre>
 */
public final class His_Equip_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String equipID;
  
  public java.lang.String attrType;
  
  public java.lang.String attrValue;
  
  public long dateTime;

  public His_Equip_Status () {
    equipID = "";
    attrType = "";
    attrValue = "";
  }

  public His_Equip_Status (final java.lang.String equipID, 
                           final java.lang.String attrType, 
                           final java.lang.String attrValue, 
                           final long dateTime) {
    this.equipID = equipID;
    this.attrType = attrType;
    this.attrValue = attrValue;
    this.dateTime = dateTime;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.His_Equip_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String equipID=");
    _ret.append(equipID != null?'\"' + equipID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String attrType=");
    _ret.append(attrType != null?'\"' + attrType + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String attrValue=");
    _ret.append(attrValue != null?'\"' + attrValue + '\"':null);
    _ret.append(",\n");
    _ret.append("long dateTime=");
    _ret.append(dateTime);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.His_Equip_Status) {
      final itransport.His_Equip_Status obj = (itransport.His_Equip_Status)o;
      boolean res = true;
      do {
        res = this.equipID == obj.equipID ||
         (this.equipID != null && obj.equipID != null && this.equipID.equals(obj.equipID));
        if (!res) break;
        res = this.attrType == obj.attrType ||
         (this.attrType != null && obj.attrType != null && this.attrType.equals(obj.attrType));
        if (!res) break;
        res = this.attrValue == obj.attrValue ||
         (this.attrValue != null && obj.attrValue != null && this.attrValue.equals(obj.attrValue));
        if (!res) break;
        res = this.dateTime == obj.dateTime;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
