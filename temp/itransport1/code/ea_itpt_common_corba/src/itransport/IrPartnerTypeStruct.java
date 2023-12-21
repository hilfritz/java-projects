package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrPartnerTypeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrPartnerTypeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrPartnerTypeStruct {
  ...
};
 * </pre>
 */
public final class IrPartnerTypeStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short PARTNER_TYPE_ID;
  
  public java.lang.String PARTNER_TYPE_DESC;
  
  public short DISP_SEQ;

  public IrPartnerTypeStruct () {
    PARTNER_TYPE_DESC = "";
  }

  public IrPartnerTypeStruct (final short PARTNER_TYPE_ID, 
                              final java.lang.String PARTNER_TYPE_DESC, 
                              final short DISP_SEQ) {
    this.PARTNER_TYPE_ID = PARTNER_TYPE_ID;
    this.PARTNER_TYPE_DESC = PARTNER_TYPE_DESC;
    this.DISP_SEQ = DISP_SEQ;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrPartnerTypeStruct {");
    _ret.append("\n");
    _ret.append("short PARTNER_TYPE_ID=");
    _ret.append(PARTNER_TYPE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String PARTNER_TYPE_DESC=");
    _ret.append(PARTNER_TYPE_DESC != null?'\"' + PARTNER_TYPE_DESC + '\"':null);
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

    if (o instanceof itransport.IrPartnerTypeStruct) {
      final itransport.IrPartnerTypeStruct obj = (itransport.IrPartnerTypeStruct)o;
      boolean res = true;
      do {
        res = this.PARTNER_TYPE_ID == obj.PARTNER_TYPE_ID;
        if (!res) break;
        res = this.PARTNER_TYPE_DESC == obj.PARTNER_TYPE_DESC ||
         (this.PARTNER_TYPE_DESC != null && obj.PARTNER_TYPE_DESC != null && this.PARTNER_TYPE_DESC.equals(obj.PARTNER_TYPE_DESC));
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
