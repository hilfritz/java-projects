package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EWayConfigStruct
 * <li> <b>Repository Id</b> IDL:itransport/EWayConfigStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EWayConfigStruct {
  ...
};
 * </pre>
 */
public final class EWayConfigStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short EWAY_CODE;
  
  public java.lang.String EWAY_LAB;
  
  public float EWAY_SRP;
  
  public float EWAY_ERP;
  
  public java.lang.String EWAY_DUP;
  
  public java.lang.String EWAY_DDO;
  
  public short EWAY_IST;
  
  public java.lang.String EWAY_NAME;

  public EWayConfigStruct () {
    EWAY_LAB = "";
    EWAY_DUP = "";
    EWAY_DDO = "";
    EWAY_NAME = "";
  }

  public EWayConfigStruct (final short EWAY_CODE, 
                           final java.lang.String EWAY_LAB, 
                           final float EWAY_SRP, 
                           final float EWAY_ERP, 
                           final java.lang.String EWAY_DUP, 
                           final java.lang.String EWAY_DDO, 
                           final short EWAY_IST, 
                           final java.lang.String EWAY_NAME) {
    this.EWAY_CODE = EWAY_CODE;
    this.EWAY_LAB = EWAY_LAB;
    this.EWAY_SRP = EWAY_SRP;
    this.EWAY_ERP = EWAY_ERP;
    this.EWAY_DUP = EWAY_DUP;
    this.EWAY_DDO = EWAY_DDO;
    this.EWAY_IST = EWAY_IST;
    this.EWAY_NAME = EWAY_NAME;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.EWayConfigStruct {");
    _ret.append("\n");
    _ret.append("short EWAY_CODE=");
    _ret.append(EWAY_CODE);
    _ret.append(",\n");
    _ret.append("java.lang.String EWAY_LAB=");
    _ret.append(EWAY_LAB != null?'\"' + EWAY_LAB + '\"':null);
    _ret.append(",\n");
    _ret.append("float EWAY_SRP=");
    _ret.append(EWAY_SRP);
    _ret.append(",\n");
    _ret.append("float EWAY_ERP=");
    _ret.append(EWAY_ERP);
    _ret.append(",\n");
    _ret.append("java.lang.String EWAY_DUP=");
    _ret.append(EWAY_DUP != null?'\"' + EWAY_DUP + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String EWAY_DDO=");
    _ret.append(EWAY_DDO != null?'\"' + EWAY_DDO + '\"':null);
    _ret.append(",\n");
    _ret.append("short EWAY_IST=");
    _ret.append(EWAY_IST);
    _ret.append(",\n");
    _ret.append("java.lang.String EWAY_NAME=");
    _ret.append(EWAY_NAME != null?'\"' + EWAY_NAME + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.EWayConfigStruct) {
      final itransport.EWayConfigStruct obj = (itransport.EWayConfigStruct)o;
      boolean res = true;
      do {
        res = this.EWAY_CODE == obj.EWAY_CODE;
        if (!res) break;
        res = this.EWAY_LAB == obj.EWAY_LAB ||
         (this.EWAY_LAB != null && obj.EWAY_LAB != null && this.EWAY_LAB.equals(obj.EWAY_LAB));
        if (!res) break;
        res = this.EWAY_SRP == obj.EWAY_SRP;
        if (!res) break;
        res = this.EWAY_ERP == obj.EWAY_ERP;
        if (!res) break;
        res = this.EWAY_DUP == obj.EWAY_DUP ||
         (this.EWAY_DUP != null && obj.EWAY_DUP != null && this.EWAY_DUP.equals(obj.EWAY_DUP));
        if (!res) break;
        res = this.EWAY_DDO == obj.EWAY_DDO ||
         (this.EWAY_DDO != null && obj.EWAY_DDO != null && this.EWAY_DDO.equals(obj.EWAY_DDO));
        if (!res) break;
        res = this.EWAY_IST == obj.EWAY_IST;
        if (!res) break;
        res = this.EWAY_NAME == obj.EWAY_NAME ||
         (this.EWAY_NAME != null && obj.EWAY_NAME != null && this.EWAY_NAME.equals(obj.EWAY_NAME));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
