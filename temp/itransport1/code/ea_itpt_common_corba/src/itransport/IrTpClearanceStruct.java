package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrTpClearanceStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrTpClearanceStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrTpClearanceStruct {
  ...
};
 * </pre>
 */
public final class IrTpClearanceStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short TP_CLEARANCE_ID;
  
  public java.lang.String TP_CLEARANCE_DESC;
  
  public short DISP_SEQ;

  public IrTpClearanceStruct () {
    TP_CLEARANCE_DESC = "";
  }

  public IrTpClearanceStruct (final short TP_CLEARANCE_ID, 
                              final java.lang.String TP_CLEARANCE_DESC, 
                              final short DISP_SEQ) {
    this.TP_CLEARANCE_ID = TP_CLEARANCE_ID;
    this.TP_CLEARANCE_DESC = TP_CLEARANCE_DESC;
    this.DISP_SEQ = DISP_SEQ;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrTpClearanceStruct {");
    _ret.append("\n");
    _ret.append("short TP_CLEARANCE_ID=");
    _ret.append(TP_CLEARANCE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String TP_CLEARANCE_DESC=");
    _ret.append(TP_CLEARANCE_DESC != null?'\"' + TP_CLEARANCE_DESC + '\"':null);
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

    if (o instanceof itransport.IrTpClearanceStruct) {
      final itransport.IrTpClearanceStruct obj = (itransport.IrTpClearanceStruct)o;
      boolean res = true;
      do {
        res = this.TP_CLEARANCE_ID == obj.TP_CLEARANCE_ID;
        if (!res) break;
        res = this.TP_CLEARANCE_DESC == obj.TP_CLEARANCE_DESC ||
         (this.TP_CLEARANCE_DESC != null && obj.TP_CLEARANCE_DESC != null && this.TP_CLEARANCE_DESC.equals(obj.TP_CLEARANCE_DESC));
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
