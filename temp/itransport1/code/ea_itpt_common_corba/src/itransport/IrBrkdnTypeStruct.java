package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrBrkdnTypeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrBrkdnTypeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrBrkdnTypeStruct {
  ...
};
 * </pre>
 */
public final class IrBrkdnTypeStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short BREAKDOWN_TYPE_ID;
  
  public java.lang.String BREAKDOWN_TYPE_DESC;
  
  public short DISP_SEQ;

  public IrBrkdnTypeStruct () {
    BREAKDOWN_TYPE_DESC = "";
  }

  public IrBrkdnTypeStruct (final short BREAKDOWN_TYPE_ID, 
                            final java.lang.String BREAKDOWN_TYPE_DESC, 
                            final short DISP_SEQ) {
    this.BREAKDOWN_TYPE_ID = BREAKDOWN_TYPE_ID;
    this.BREAKDOWN_TYPE_DESC = BREAKDOWN_TYPE_DESC;
    this.DISP_SEQ = DISP_SEQ;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrBrkdnTypeStruct {");
    _ret.append("\n");
    _ret.append("short BREAKDOWN_TYPE_ID=");
    _ret.append(BREAKDOWN_TYPE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String BREAKDOWN_TYPE_DESC=");
    _ret.append(BREAKDOWN_TYPE_DESC != null?'\"' + BREAKDOWN_TYPE_DESC + '\"':null);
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

    if (o instanceof itransport.IrBrkdnTypeStruct) {
      final itransport.IrBrkdnTypeStruct obj = (itransport.IrBrkdnTypeStruct)o;
      boolean res = true;
      do {
        res = this.BREAKDOWN_TYPE_ID == obj.BREAKDOWN_TYPE_ID;
        if (!res) break;
        res = this.BREAKDOWN_TYPE_DESC == obj.BREAKDOWN_TYPE_DESC ||
         (this.BREAKDOWN_TYPE_DESC != null && obj.BREAKDOWN_TYPE_DESC != null && this.BREAKDOWN_TYPE_DESC.equals(obj.BREAKDOWN_TYPE_DESC));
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
