package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrVisibilityStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrVisibilityStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrVisibilityStruct {
  ...
};
 * </pre>
 */
public final class IrVisibilityStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short VISIBILITY_ID;
  
  public java.lang.String VISIBILITY_DESC;
  
  public short DISP_SEQ;

  public IrVisibilityStruct () {
    VISIBILITY_DESC = "";
  }

  public IrVisibilityStruct (final short VISIBILITY_ID, 
                             final java.lang.String VISIBILITY_DESC, 
                             final short DISP_SEQ) {
    this.VISIBILITY_ID = VISIBILITY_ID;
    this.VISIBILITY_DESC = VISIBILITY_DESC;
    this.DISP_SEQ = DISP_SEQ;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrVisibilityStruct {");
    _ret.append("\n");
    _ret.append("short VISIBILITY_ID=");
    _ret.append(VISIBILITY_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String VISIBILITY_DESC=");
    _ret.append(VISIBILITY_DESC != null?'\"' + VISIBILITY_DESC + '\"':null);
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

    if (o instanceof itransport.IrVisibilityStruct) {
      final itransport.IrVisibilityStruct obj = (itransport.IrVisibilityStruct)o;
      boolean res = true;
      do {
        res = this.VISIBILITY_ID == obj.VISIBILITY_ID;
        if (!res) break;
        res = this.VISIBILITY_DESC == obj.VISIBILITY_DESC ||
         (this.VISIBILITY_DESC != null && obj.VISIBILITY_DESC != null && this.VISIBILITY_DESC.equals(obj.VISIBILITY_DESC));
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
