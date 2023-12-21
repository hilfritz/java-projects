package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrRdwkTypeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrRdwkTypeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrRdwkTypeStruct {
  ...
};
 * </pre>
 */
public final class IrRdwkTypeStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short RDWK_TYPE_ID;
  
  public java.lang.String RDWK_TYPE_DESC;
  
  public short DISP_SEQ;

  public IrRdwkTypeStruct () {
    RDWK_TYPE_DESC = "";
  }

  public IrRdwkTypeStruct (final short RDWK_TYPE_ID, 
                           final java.lang.String RDWK_TYPE_DESC, 
                           final short DISP_SEQ) {
    this.RDWK_TYPE_ID = RDWK_TYPE_ID;
    this.RDWK_TYPE_DESC = RDWK_TYPE_DESC;
    this.DISP_SEQ = DISP_SEQ;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrRdwkTypeStruct {");
    _ret.append("\n");
    _ret.append("short RDWK_TYPE_ID=");
    _ret.append(RDWK_TYPE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String RDWK_TYPE_DESC=");
    _ret.append(RDWK_TYPE_DESC != null?'\"' + RDWK_TYPE_DESC + '\"':null);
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

    if (o instanceof itransport.IrRdwkTypeStruct) {
      final itransport.IrRdwkTypeStruct obj = (itransport.IrRdwkTypeStruct)o;
      boolean res = true;
      do {
        res = this.RDWK_TYPE_ID == obj.RDWK_TYPE_ID;
        if (!res) break;
        res = this.RDWK_TYPE_DESC == obj.RDWK_TYPE_DESC ||
         (this.RDWK_TYPE_DESC != null && obj.RDWK_TYPE_DESC != null && this.RDWK_TYPE_DESC.equals(obj.RDWK_TYPE_DESC));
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
