package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_CMD
 * <li> <b>Repository Id</b> IDL:itransport/T_CMD:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_CMD {
  ...
};
 * </pre>
 */
public final class T_CMD implements org.omg.CORBA.portable.IDLEntity {
  
  public int SCNID;
  
  public java.lang.String equipmentid;
  
  public java.lang.String AttrCode;
  
  public java.lang.String AttrValue;
  
  public short Delay;
  
  public short Confirm;

  public T_CMD () {
    equipmentid = "";
    AttrCode = "";
    AttrValue = "";
  }

  public T_CMD (final int SCNID, 
                final java.lang.String equipmentid, 
                final java.lang.String AttrCode, 
                final java.lang.String AttrValue, 
                final short Delay, 
                final short Confirm) {
    this.SCNID = SCNID;
    this.equipmentid = equipmentid;
    this.AttrCode = AttrCode;
    this.AttrValue = AttrValue;
    this.Delay = Delay;
    this.Confirm = Confirm;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.T_CMD {");
    _ret.append("\n");
    _ret.append("int SCNID=");
    _ret.append(SCNID);
    _ret.append(",\n");
    _ret.append("java.lang.String equipmentid=");
    _ret.append(equipmentid != null?'\"' + equipmentid + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String AttrCode=");
    _ret.append(AttrCode != null?'\"' + AttrCode + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String AttrValue=");
    _ret.append(AttrValue != null?'\"' + AttrValue + '\"':null);
    _ret.append(",\n");
    _ret.append("short Delay=");
    _ret.append(Delay);
    _ret.append(",\n");
    _ret.append("short Confirm=");
    _ret.append(Confirm);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.T_CMD) {
      final itransport.T_CMD obj = (itransport.T_CMD)o;
      boolean res = true;
      do {
        res = this.SCNID == obj.SCNID;
        if (!res) break;
        res = this.equipmentid == obj.equipmentid ||
         (this.equipmentid != null && obj.equipmentid != null && this.equipmentid.equals(obj.equipmentid));
        if (!res) break;
        res = this.AttrCode == obj.AttrCode ||
         (this.AttrCode != null && obj.AttrCode != null && this.AttrCode.equals(obj.AttrCode));
        if (!res) break;
        res = this.AttrValue == obj.AttrValue ||
         (this.AttrValue != null && obj.AttrValue != null && this.AttrValue.equals(obj.AttrValue));
        if (!res) break;
        res = this.Delay == obj.Delay;
        if (!res) break;
        res = this.Confirm == obj.Confirm;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
