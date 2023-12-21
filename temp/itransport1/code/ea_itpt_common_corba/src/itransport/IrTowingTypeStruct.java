package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrTowingTypeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrTowingTypeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrTowingTypeStruct {
  ...
};
 * </pre>
 */
public final class IrTowingTypeStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short TOWING_TYPE_ID;
  
  public java.lang.String TOWING_TYPE_DESC;
  
  public short DISP_SEQ;

  public IrTowingTypeStruct () {
    TOWING_TYPE_DESC = "";
  }

  public IrTowingTypeStruct (final short TOWING_TYPE_ID, 
                             final java.lang.String TOWING_TYPE_DESC, 
                             final short DISP_SEQ) {
    this.TOWING_TYPE_ID = TOWING_TYPE_ID;
    this.TOWING_TYPE_DESC = TOWING_TYPE_DESC;
    this.DISP_SEQ = DISP_SEQ;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrTowingTypeStruct {");
    _ret.append("\n");
    _ret.append("short TOWING_TYPE_ID=");
    _ret.append(TOWING_TYPE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String TOWING_TYPE_DESC=");
    _ret.append(TOWING_TYPE_DESC != null?'\"' + TOWING_TYPE_DESC + '\"':null);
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

    if (o instanceof itransport.IrTowingTypeStruct) {
      final itransport.IrTowingTypeStruct obj = (itransport.IrTowingTypeStruct)o;
      boolean res = true;
      do {
        res = this.TOWING_TYPE_ID == obj.TOWING_TYPE_ID;
        if (!res) break;
        res = this.TOWING_TYPE_DESC == obj.TOWING_TYPE_DESC ||
         (this.TOWING_TYPE_DESC != null && obj.TOWING_TYPE_DESC != null && this.TOWING_TYPE_DESC.equals(obj.TOWING_TYPE_DESC));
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
