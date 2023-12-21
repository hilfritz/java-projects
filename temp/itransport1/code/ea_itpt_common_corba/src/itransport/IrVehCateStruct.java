package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrVehCateStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrVehCateStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrVehCateStruct {
  ...
};
 * </pre>
 */
public final class IrVehCateStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short VEH_CATE_ID;
  
  public java.lang.String VEH_CATE_DESC;
  
  public short TOW_FLAG;
  
  public short DISP_SEQ;

  public IrVehCateStruct () {
    VEH_CATE_DESC = "";
  }

  public IrVehCateStruct (final short VEH_CATE_ID, 
                          final java.lang.String VEH_CATE_DESC, 
                          final short TOW_FLAG, 
                          final short DISP_SEQ) {
    this.VEH_CATE_ID = VEH_CATE_ID;
    this.VEH_CATE_DESC = VEH_CATE_DESC;
    this.TOW_FLAG = TOW_FLAG;
    this.DISP_SEQ = DISP_SEQ;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrVehCateStruct {");
    _ret.append("\n");
    _ret.append("short VEH_CATE_ID=");
    _ret.append(VEH_CATE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String VEH_CATE_DESC=");
    _ret.append(VEH_CATE_DESC != null?'\"' + VEH_CATE_DESC + '\"':null);
    _ret.append(",\n");
    _ret.append("short TOW_FLAG=");
    _ret.append(TOW_FLAG);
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

    if (o instanceof itransport.IrVehCateStruct) {
      final itransport.IrVehCateStruct obj = (itransport.IrVehCateStruct)o;
      boolean res = true;
      do {
        res = this.VEH_CATE_ID == obj.VEH_CATE_ID;
        if (!res) break;
        res = this.VEH_CATE_DESC == obj.VEH_CATE_DESC ||
         (this.VEH_CATE_DESC != null && obj.VEH_CATE_DESC != null && this.VEH_CATE_DESC.equals(obj.VEH_CATE_DESC));
        if (!res) break;
        res = this.TOW_FLAG == obj.TOW_FLAG;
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
