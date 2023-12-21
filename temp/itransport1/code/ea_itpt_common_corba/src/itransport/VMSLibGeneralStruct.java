package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VMSLibGeneralStruct
 * <li> <b>Repository Id</b> IDL:itransport/VMSLibGeneralStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct VMSLibGeneralStruct {
  ...
};
 * </pre>
 */
public final class VMSLibGeneralStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String VMS_TYPE;
  
  public short EWAY_CODE;
  
  public int CATEGORY_LABEL;

  public VMSLibGeneralStruct () {
    VMS_TYPE = "";
  }

  public VMSLibGeneralStruct (final java.lang.String VMS_TYPE, 
                              final short EWAY_CODE, 
                              final int CATEGORY_LABEL) {
    this.VMS_TYPE = VMS_TYPE;
    this.EWAY_CODE = EWAY_CODE;
    this.CATEGORY_LABEL = CATEGORY_LABEL;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.VMSLibGeneralStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String VMS_TYPE=");
    _ret.append(VMS_TYPE != null?'\"' + VMS_TYPE + '\"':null);
    _ret.append(",\n");
    _ret.append("short EWAY_CODE=");
    _ret.append(EWAY_CODE);
    _ret.append(",\n");
    _ret.append("int CATEGORY_LABEL=");
    _ret.append(CATEGORY_LABEL);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.VMSLibGeneralStruct) {
      final itransport.VMSLibGeneralStruct obj = (itransport.VMSLibGeneralStruct)o;
      boolean res = true;
      do {
        res = this.VMS_TYPE == obj.VMS_TYPE ||
         (this.VMS_TYPE != null && obj.VMS_TYPE != null && this.VMS_TYPE.equals(obj.VMS_TYPE));
        if (!res) break;
        res = this.EWAY_CODE == obj.EWAY_CODE;
        if (!res) break;
        res = this.CATEGORY_LABEL == obj.CATEGORY_LABEL;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
