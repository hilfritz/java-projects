package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrExitStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrExitStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrExitStruct {
  ...
};
 * </pre>
 */
public final class IrExitStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String EXIT_CODE;
  
  public java.lang.String EXIT_NAME;
  
  public java.lang.String EWAY_LAB;
  
  public short DIR;
  
  public float KM_MARK;

  public IrExitStruct () {
    EXIT_CODE = "";
    EXIT_NAME = "";
    EWAY_LAB = "";
  }

  public IrExitStruct (final java.lang.String EXIT_CODE, 
                       final java.lang.String EXIT_NAME, 
                       final java.lang.String EWAY_LAB, 
                       final short DIR, 
                       final float KM_MARK) {
    this.EXIT_CODE = EXIT_CODE;
    this.EXIT_NAME = EXIT_NAME;
    this.EWAY_LAB = EWAY_LAB;
    this.DIR = DIR;
    this.KM_MARK = KM_MARK;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrExitStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String EXIT_CODE=");
    _ret.append(EXIT_CODE != null?'\"' + EXIT_CODE + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String EXIT_NAME=");
    _ret.append(EXIT_NAME != null?'\"' + EXIT_NAME + '\"':null);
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

    if (o instanceof itransport.IrExitStruct) {
      final itransport.IrExitStruct obj = (itransport.IrExitStruct)o;
      boolean res = true;
      do {
        res = this.EXIT_CODE == obj.EXIT_CODE ||
         (this.EXIT_CODE != null && obj.EXIT_CODE != null && this.EXIT_CODE.equals(obj.EXIT_CODE));
        if (!res) break;
        res = this.EXIT_NAME == obj.EXIT_NAME ||
         (this.EXIT_NAME != null && obj.EXIT_NAME != null && this.EXIT_NAME.equals(obj.EXIT_NAME));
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
