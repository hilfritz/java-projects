package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrAccidentTypeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrAccidentTypeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrAccidentTypeStruct {
  ...
};
 * </pre>
 */
public final class IrAccidentTypeStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short ACC_TYPE_ID;
  
  public java.lang.String ACC_TYPE_DESC;
  
  public short DISP_SEQ;

  public IrAccidentTypeStruct () {
    ACC_TYPE_DESC = "";
  }

  public IrAccidentTypeStruct (final short ACC_TYPE_ID, 
                               final java.lang.String ACC_TYPE_DESC, 
                               final short DISP_SEQ) {
    this.ACC_TYPE_ID = ACC_TYPE_ID;
    this.ACC_TYPE_DESC = ACC_TYPE_DESC;
    this.DISP_SEQ = DISP_SEQ;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrAccidentTypeStruct {");
    _ret.append("\n");
    _ret.append("short ACC_TYPE_ID=");
    _ret.append(ACC_TYPE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String ACC_TYPE_DESC=");
    _ret.append(ACC_TYPE_DESC != null?'\"' + ACC_TYPE_DESC + '\"':null);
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

    if (o instanceof itransport.IrAccidentTypeStruct) {
      final itransport.IrAccidentTypeStruct obj = (itransport.IrAccidentTypeStruct)o;
      boolean res = true;
      do {
        res = this.ACC_TYPE_ID == obj.ACC_TYPE_ID;
        if (!res) break;
        res = this.ACC_TYPE_DESC == obj.ACC_TYPE_DESC ||
         (this.ACC_TYPE_DESC != null && obj.ACC_TYPE_DESC != null && this.ACC_TYPE_DESC.equals(obj.ACC_TYPE_DESC));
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
