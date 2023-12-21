package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrVeriStateStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrVeriStateStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrVeriStateStruct {
  ...
};
 * </pre>
 */
public final class IrVeriStateStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short VERI_STATE_ID;
  
  public java.lang.String VERI_STATE_DESC;

  public IrVeriStateStruct () {
    VERI_STATE_DESC = "";
  }

  public IrVeriStateStruct (final short VERI_STATE_ID, 
                            final java.lang.String VERI_STATE_DESC) {
    this.VERI_STATE_ID = VERI_STATE_ID;
    this.VERI_STATE_DESC = VERI_STATE_DESC;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrVeriStateStruct {");
    _ret.append("\n");
    _ret.append("short VERI_STATE_ID=");
    _ret.append(VERI_STATE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String VERI_STATE_DESC=");
    _ret.append(VERI_STATE_DESC != null?'\"' + VERI_STATE_DESC + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IrVeriStateStruct) {
      final itransport.IrVeriStateStruct obj = (itransport.IrVeriStateStruct)o;
      boolean res = true;
      do {
        res = this.VERI_STATE_ID == obj.VERI_STATE_ID;
        if (!res) break;
        res = this.VERI_STATE_DESC == obj.VERI_STATE_DESC ||
         (this.VERI_STATE_DESC != null && obj.VERI_STATE_DESC != null && this.VERI_STATE_DESC.equals(obj.VERI_STATE_DESC));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
