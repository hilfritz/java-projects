package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrDirStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrDirStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrDirStruct {
  ...
};
 * </pre>
 */
public final class IrDirStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short DIR_ID;
  
  public java.lang.String EWAY_NAME;
  
  public java.lang.String DIR_DESC;

  public IrDirStruct () {
    EWAY_NAME = "";
    DIR_DESC = "";
  }

  public IrDirStruct (final short DIR_ID, 
                      final java.lang.String EWAY_NAME, 
                      final java.lang.String DIR_DESC) {
    this.DIR_ID = DIR_ID;
    this.EWAY_NAME = EWAY_NAME;
    this.DIR_DESC = DIR_DESC;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrDirStruct {");
    _ret.append("\n");
    _ret.append("short DIR_ID=");
    _ret.append(DIR_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String EWAY_NAME=");
    _ret.append(EWAY_NAME != null?'\"' + EWAY_NAME + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DIR_DESC=");
    _ret.append(DIR_DESC != null?'\"' + DIR_DESC + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IrDirStruct) {
      final itransport.IrDirStruct obj = (itransport.IrDirStruct)o;
      boolean res = true;
      do {
        res = this.DIR_ID == obj.DIR_ID;
        if (!res) break;
        res = this.EWAY_NAME == obj.EWAY_NAME ||
         (this.EWAY_NAME != null && obj.EWAY_NAME != null && this.EWAY_NAME.equals(obj.EWAY_NAME));
        if (!res) break;
        res = this.DIR_DESC == obj.DIR_DESC ||
         (this.DIR_DESC != null && obj.DIR_DESC != null && this.DIR_DESC.equals(obj.DIR_DESC));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
