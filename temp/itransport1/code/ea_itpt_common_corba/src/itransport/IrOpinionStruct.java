package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrOpinionStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrOpinionStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrOpinionStruct {
  ...
};
 * </pre>
 */
public final class IrOpinionStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short OPINION_ID;
  
  public java.lang.String OPINION_DESC;
  
  public short DISP_SEQ;

  public IrOpinionStruct () {
    OPINION_DESC = "";
  }

  public IrOpinionStruct (final short OPINION_ID, 
                          final java.lang.String OPINION_DESC, 
                          final short DISP_SEQ) {
    this.OPINION_ID = OPINION_ID;
    this.OPINION_DESC = OPINION_DESC;
    this.DISP_SEQ = DISP_SEQ;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrOpinionStruct {");
    _ret.append("\n");
    _ret.append("short OPINION_ID=");
    _ret.append(OPINION_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String OPINION_DESC=");
    _ret.append(OPINION_DESC != null?'\"' + OPINION_DESC + '\"':null);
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

    if (o instanceof itransport.IrOpinionStruct) {
      final itransport.IrOpinionStruct obj = (itransport.IrOpinionStruct)o;
      boolean res = true;
      do {
        res = this.OPINION_ID == obj.OPINION_ID;
        if (!res) break;
        res = this.OPINION_DESC == obj.OPINION_DESC ||
         (this.OPINION_DESC != null && obj.OPINION_DESC != null && this.OPINION_DESC.equals(obj.OPINION_DESC));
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
