package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrSourceStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrSourceStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrSourceStruct {
  ...
};
 * </pre>
 */
public final class IrSourceStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short SOURCE_ID;
  
  public java.lang.String SOURCE_DESC;
  
  public short DISP_SEQ;

  public IrSourceStruct () {
    SOURCE_DESC = "";
  }

  public IrSourceStruct (final short SOURCE_ID, 
                         final java.lang.String SOURCE_DESC, 
                         final short DISP_SEQ) {
    this.SOURCE_ID = SOURCE_ID;
    this.SOURCE_DESC = SOURCE_DESC;
    this.DISP_SEQ = DISP_SEQ;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrSourceStruct {");
    _ret.append("\n");
    _ret.append("short SOURCE_ID=");
    _ret.append(SOURCE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String SOURCE_DESC=");
    _ret.append(SOURCE_DESC != null?'\"' + SOURCE_DESC + '\"':null);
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

    if (o instanceof itransport.IrSourceStruct) {
      final itransport.IrSourceStruct obj = (itransport.IrSourceStruct)o;
      boolean res = true;
      do {
        res = this.SOURCE_ID == obj.SOURCE_ID;
        if (!res) break;
        res = this.SOURCE_DESC == obj.SOURCE_DESC ||
         (this.SOURCE_DESC != null && obj.SOURCE_DESC != null && this.SOURCE_DESC.equals(obj.SOURCE_DESC));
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
