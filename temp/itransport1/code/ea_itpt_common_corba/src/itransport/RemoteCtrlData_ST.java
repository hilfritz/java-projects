package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RemoteCtrlData_ST
 * <li> <b>Repository Id</b> IDL:itransport/RemoteCtrlData_ST:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RemoteCtrlData_ST {
  ...
};
 * </pre>
 */
public final class RemoteCtrlData_ST implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String equipType;
  
  public java.lang.String equipID;
  
  public java.lang.String cmdCode;
  
  public java.lang.String cmdValue;

  public RemoteCtrlData_ST () {
    equipType = "";
    equipID = "";
    cmdCode = "";
    cmdValue = "";
  }

  public RemoteCtrlData_ST (final java.lang.String equipType, 
                            final java.lang.String equipID, 
                            final java.lang.String cmdCode, 
                            final java.lang.String cmdValue) {
    this.equipType = equipType;
    this.equipID = equipID;
    this.cmdCode = cmdCode;
    this.cmdValue = cmdValue;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.RemoteCtrlData_ST {");
    _ret.append("\n");
    _ret.append("java.lang.String equipType=");
    _ret.append(equipType != null?'\"' + equipType + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String equipID=");
    _ret.append(equipID != null?'\"' + equipID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String cmdCode=");
    _ret.append(cmdCode != null?'\"' + cmdCode + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String cmdValue=");
    _ret.append(cmdValue != null?'\"' + cmdValue + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.RemoteCtrlData_ST) {
      final itransport.RemoteCtrlData_ST obj = (itransport.RemoteCtrlData_ST)o;
      boolean res = true;
      do {
        res = this.equipType == obj.equipType ||
         (this.equipType != null && obj.equipType != null && this.equipType.equals(obj.equipType));
        if (!res) break;
        res = this.equipID == obj.equipID ||
         (this.equipID != null && obj.equipID != null && this.equipID.equals(obj.equipID));
        if (!res) break;
        res = this.cmdCode == obj.cmdCode ||
         (this.cmdCode != null && obj.cmdCode != null && this.cmdCode.equals(obj.cmdCode));
        if (!res) break;
        res = this.cmdValue == obj.cmdValue ||
         (this.cmdValue != null && obj.cmdValue != null && this.cmdValue.equals(obj.cmdValue));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
