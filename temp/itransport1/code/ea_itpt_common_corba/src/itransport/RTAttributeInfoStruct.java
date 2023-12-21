package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RTAttributeInfoStruct
 * <li> <b>Repository Id</b> IDL:itransport/RTAttributeInfoStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RTAttributeInfoStruct {
  ...
};
 * </pre>
 */
public final class RTAttributeInfoStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String equipId;
  
  public java.lang.String attrType;
  
  public java.lang.String attrValue;
  
  public long detDate;

  public RTAttributeInfoStruct () {
    equipId = "";
    attrType = "";
    attrValue = "";
  }

  public RTAttributeInfoStruct (final java.lang.String equipId, 
                                final java.lang.String attrType, 
                                final java.lang.String attrValue, 
                                final long detDate) {
    this.equipId = equipId;
    this.attrType = attrType;
    this.attrValue = attrValue;
    this.detDate = detDate;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.RTAttributeInfoStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String equipId=");
    _ret.append(equipId != null?'\"' + equipId + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String attrType=");
    _ret.append(attrType != null?'\"' + attrType + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String attrValue=");
    _ret.append(attrValue != null?'\"' + attrValue + '\"':null);
    _ret.append(",\n");
    _ret.append("long detDate=");
    _ret.append(detDate);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.RTAttributeInfoStruct) {
      final itransport.RTAttributeInfoStruct obj = (itransport.RTAttributeInfoStruct)o;
      boolean res = true;
      do {
        res = this.equipId == obj.equipId ||
         (this.equipId != null && obj.equipId != null && this.equipId.equals(obj.equipId));
        if (!res) break;
        res = this.attrType == obj.attrType ||
         (this.attrType != null && obj.attrType != null && this.attrType.equals(obj.attrType));
        if (!res) break;
        res = this.attrValue == obj.attrValue ||
         (this.attrValue != null && obj.attrValue != null && this.attrValue.equals(obj.attrValue));
        if (!res) break;
        res = this.detDate == obj.detDate;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
