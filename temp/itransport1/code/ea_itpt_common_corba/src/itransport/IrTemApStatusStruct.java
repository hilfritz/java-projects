package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrTemApStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrTemApStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrTemApStatusStruct {
  ...
};
 * </pre>
 */
public final class IrTemApStatusStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short TEM_AP_STATUS_ID;
  
  public java.lang.String TEM_AP_STATUS_DESC;

  public IrTemApStatusStruct () {
    TEM_AP_STATUS_DESC = "";
  }

  public IrTemApStatusStruct (final short TEM_AP_STATUS_ID, 
                              final java.lang.String TEM_AP_STATUS_DESC) {
    this.TEM_AP_STATUS_ID = TEM_AP_STATUS_ID;
    this.TEM_AP_STATUS_DESC = TEM_AP_STATUS_DESC;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrTemApStatusStruct {");
    _ret.append("\n");
    _ret.append("short TEM_AP_STATUS_ID=");
    _ret.append(TEM_AP_STATUS_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String TEM_AP_STATUS_DESC=");
    _ret.append(TEM_AP_STATUS_DESC != null?'\"' + TEM_AP_STATUS_DESC + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IrTemApStatusStruct) {
      final itransport.IrTemApStatusStruct obj = (itransport.IrTemApStatusStruct)o;
      boolean res = true;
      do {
        res = this.TEM_AP_STATUS_ID == obj.TEM_AP_STATUS_ID;
        if (!res) break;
        res = this.TEM_AP_STATUS_DESC == obj.TEM_AP_STATUS_DESC ||
         (this.TEM_AP_STATUS_DESC != null && obj.TEM_AP_STATUS_DESC != null && this.TEM_AP_STATUS_DESC.equals(obj.TEM_AP_STATUS_DESC));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
