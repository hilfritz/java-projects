package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FaxIrItemStruct
 * <li> <b>Repository Id</b> IDL:itransport/FaxIrItemStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FaxIrItemStruct {
  ...
};
 * </pre>
 */
public final class FaxIrItemStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String IR_FIELD;
  
  public short DISP_SEQ;
  
  public java.lang.String FIELD_DESC;

  public FaxIrItemStruct () {
    IR_FIELD = "";
    FIELD_DESC = "";
  }

  public FaxIrItemStruct (final java.lang.String IR_FIELD, 
                          final short DISP_SEQ, 
                          final java.lang.String FIELD_DESC) {
    this.IR_FIELD = IR_FIELD;
    this.DISP_SEQ = DISP_SEQ;
    this.FIELD_DESC = FIELD_DESC;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.FaxIrItemStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String IR_FIELD=");
    _ret.append(IR_FIELD != null?'\"' + IR_FIELD + '\"':null);
    _ret.append(",\n");
    _ret.append("short DISP_SEQ=");
    _ret.append(DISP_SEQ);
    _ret.append(",\n");
    _ret.append("java.lang.String FIELD_DESC=");
    _ret.append(FIELD_DESC != null?'\"' + FIELD_DESC + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.FaxIrItemStruct) {
      final itransport.FaxIrItemStruct obj = (itransport.FaxIrItemStruct)o;
      boolean res = true;
      do {
        res = this.IR_FIELD == obj.IR_FIELD ||
         (this.IR_FIELD != null && obj.IR_FIELD != null && this.IR_FIELD.equals(obj.IR_FIELD));
        if (!res) break;
        res = this.DISP_SEQ == obj.DISP_SEQ;
        if (!res) break;
        res = this.FIELD_DESC == obj.FIELD_DESC ||
         (this.FIELD_DESC != null && obj.FIELD_DESC != null && this.FIELD_DESC.equals(obj.FIELD_DESC));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
