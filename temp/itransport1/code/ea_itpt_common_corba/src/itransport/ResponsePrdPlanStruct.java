package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ResponsePrdPlanStruct
 * <li> <b>Repository Id</b> IDL:itransport/ResponsePrdPlanStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ResponsePrdPlanStruct {
  ...
};
 * </pre>
 */
public final class ResponsePrdPlanStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public int RES_ID;
  
  public int PP_ID;
  
  public java.lang.String EQT_ID;
  
  public java.lang.String ATTR_NAME;
  
  public java.lang.String ATTR_VALUE;

  public ResponsePrdPlanStruct () {
    EQT_ID = "";
    ATTR_NAME = "";
    ATTR_VALUE = "";
  }

  public ResponsePrdPlanStruct (final int RES_ID, 
                                final int PP_ID, 
                                final java.lang.String EQT_ID, 
                                final java.lang.String ATTR_NAME, 
                                final java.lang.String ATTR_VALUE) {
    this.RES_ID = RES_ID;
    this.PP_ID = PP_ID;
    this.EQT_ID = EQT_ID;
    this.ATTR_NAME = ATTR_NAME;
    this.ATTR_VALUE = ATTR_VALUE;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.ResponsePrdPlanStruct {");
    _ret.append("\n");
    _ret.append("int RES_ID=");
    _ret.append(RES_ID);
    _ret.append(",\n");
    _ret.append("int PP_ID=");
    _ret.append(PP_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String EQT_ID=");
    _ret.append(EQT_ID != null?'\"' + EQT_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ATTR_NAME=");
    _ret.append(ATTR_NAME != null?'\"' + ATTR_NAME + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ATTR_VALUE=");
    _ret.append(ATTR_VALUE != null?'\"' + ATTR_VALUE + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.ResponsePrdPlanStruct) {
      final itransport.ResponsePrdPlanStruct obj = (itransport.ResponsePrdPlanStruct)o;
      boolean res = true;
      do {
        res = this.RES_ID == obj.RES_ID;
        if (!res) break;
        res = this.PP_ID == obj.PP_ID;
        if (!res) break;
        res = this.EQT_ID == obj.EQT_ID ||
         (this.EQT_ID != null && obj.EQT_ID != null && this.EQT_ID.equals(obj.EQT_ID));
        if (!res) break;
        res = this.ATTR_NAME == obj.ATTR_NAME ||
         (this.ATTR_NAME != null && obj.ATTR_NAME != null && this.ATTR_NAME.equals(obj.ATTR_NAME));
        if (!res) break;
        res = this.ATTR_VALUE == obj.ATTR_VALUE ||
         (this.ATTR_VALUE != null && obj.ATTR_VALUE != null && this.ATTR_VALUE.equals(obj.ATTR_VALUE));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
