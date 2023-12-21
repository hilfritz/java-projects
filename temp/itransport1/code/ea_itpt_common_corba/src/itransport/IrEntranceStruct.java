package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrEntranceStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrEntranceStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrEntranceStruct {
  ...
};
 * </pre>
 */
public final class IrEntranceStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String ENTRANCE_CODE;
  
  public java.lang.String ENTRANCE_NAME;
  
  public java.lang.String EWAY_LAB;
  
  public short DIR;
  
  public float KM_MARK;

  public IrEntranceStruct () {
    ENTRANCE_CODE = "";
    ENTRANCE_NAME = "";
    EWAY_LAB = "";
  }

  public IrEntranceStruct (final java.lang.String ENTRANCE_CODE, 
                           final java.lang.String ENTRANCE_NAME, 
                           final java.lang.String EWAY_LAB, 
                           final short DIR, 
                           final float KM_MARK) {
    this.ENTRANCE_CODE = ENTRANCE_CODE;
    this.ENTRANCE_NAME = ENTRANCE_NAME;
    this.EWAY_LAB = EWAY_LAB;
    this.DIR = DIR;
    this.KM_MARK = KM_MARK;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrEntranceStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String ENTRANCE_CODE=");
    _ret.append(ENTRANCE_CODE != null?'\"' + ENTRANCE_CODE + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ENTRANCE_NAME=");
    _ret.append(ENTRANCE_NAME != null?'\"' + ENTRANCE_NAME + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String EWAY_LAB=");
    _ret.append(EWAY_LAB != null?'\"' + EWAY_LAB + '\"':null);
    _ret.append(",\n");
    _ret.append("short DIR=");
    _ret.append(DIR);
    _ret.append(",\n");
    _ret.append("float KM_MARK=");
    _ret.append(KM_MARK);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IrEntranceStruct) {
      final itransport.IrEntranceStruct obj = (itransport.IrEntranceStruct)o;
      boolean res = true;
      do {
        res = this.ENTRANCE_CODE == obj.ENTRANCE_CODE ||
         (this.ENTRANCE_CODE != null && obj.ENTRANCE_CODE != null && this.ENTRANCE_CODE.equals(obj.ENTRANCE_CODE));
        if (!res) break;
        res = this.ENTRANCE_NAME == obj.ENTRANCE_NAME ||
         (this.ENTRANCE_NAME != null && obj.ENTRANCE_NAME != null && this.ENTRANCE_NAME.equals(obj.ENTRANCE_NAME));
        if (!res) break;
        res = this.EWAY_LAB == obj.EWAY_LAB ||
         (this.EWAY_LAB != null && obj.EWAY_LAB != null && this.EWAY_LAB.equals(obj.EWAY_LAB));
        if (!res) break;
        res = this.DIR == obj.DIR;
        if (!res) break;
        res = this.KM_MARK == obj.KM_MARK;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
