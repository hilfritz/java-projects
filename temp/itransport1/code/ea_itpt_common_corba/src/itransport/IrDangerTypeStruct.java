package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrDangerTypeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrDangerTypeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrDangerTypeStruct {
  ...
};
 * </pre>
 */
public final class IrDangerTypeStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short DANGER_TYPE_ID;
  
  public java.lang.String DANGER_TYPE_DESC;
  
  public short DISP_SEQ;

  public IrDangerTypeStruct () {
    DANGER_TYPE_DESC = "";
  }

  public IrDangerTypeStruct (final short DANGER_TYPE_ID, 
                             final java.lang.String DANGER_TYPE_DESC, 
                             final short DISP_SEQ) {
    this.DANGER_TYPE_ID = DANGER_TYPE_ID;
    this.DANGER_TYPE_DESC = DANGER_TYPE_DESC;
    this.DISP_SEQ = DISP_SEQ;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrDangerTypeStruct {");
    _ret.append("\n");
    _ret.append("short DANGER_TYPE_ID=");
    _ret.append(DANGER_TYPE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String DANGER_TYPE_DESC=");
    _ret.append(DANGER_TYPE_DESC != null?'\"' + DANGER_TYPE_DESC + '\"':null);
    _ret.append(",\n");
    _ret.append("short DISP_SEQ=");
    _ret.append(DISP_SEQ);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IrDangerTypeStruct) {
      final itransport.IrDangerTypeStruct obj = (itransport.IrDangerTypeStruct)o;
      boolean res = true;
      do {
        res = this.DANGER_TYPE_ID == obj.DANGER_TYPE_ID;
        if (!res) break;
        res = this.DANGER_TYPE_DESC == obj.DANGER_TYPE_DESC ||
         (this.DANGER_TYPE_DESC != null && obj.DANGER_TYPE_DESC != null && this.DANGER_TYPE_DESC.equals(obj.DANGER_TYPE_DESC));
        if (!res) break;
        res = this.DISP_SEQ == obj.DISP_SEQ;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
