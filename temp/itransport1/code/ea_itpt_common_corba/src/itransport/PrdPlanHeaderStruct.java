package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PrdPlanHeaderStruct
 * <li> <b>Repository Id</b> IDL:itransport/PrdPlanHeaderStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PrdPlanHeaderStruct {
  ...
};
 * </pre>
 */
public final class PrdPlanHeaderStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public int PP_ID;
  
  public java.lang.String PP;
  
  public short PP_TYPE;
  
  public int EXTERNAL_ID;
  
  public short INHIBITION;
  
  public short FIRE_MODE;
  
  public short DEACTIVATION;
  
  public short ZONE_ID;

  public PrdPlanHeaderStruct () {
    PP = "";
  }

  public PrdPlanHeaderStruct (final int PP_ID, 
                              final java.lang.String PP, 
                              final short PP_TYPE, 
                              final int EXTERNAL_ID, 
                              final short INHIBITION, 
                              final short FIRE_MODE, 
                              final short DEACTIVATION, 
                              final short ZONE_ID) {
    this.PP_ID = PP_ID;
    this.PP = PP;
    this.PP_TYPE = PP_TYPE;
    this.EXTERNAL_ID = EXTERNAL_ID;
    this.INHIBITION = INHIBITION;
    this.FIRE_MODE = FIRE_MODE;
    this.DEACTIVATION = DEACTIVATION;
    this.ZONE_ID = ZONE_ID;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.PrdPlanHeaderStruct {");
    _ret.append("\n");
    _ret.append("int PP_ID=");
    _ret.append(PP_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String PP=");
    _ret.append(PP != null?'\"' + PP + '\"':null);
    _ret.append(",\n");
    _ret.append("short PP_TYPE=");
    _ret.append(PP_TYPE);
    _ret.append(",\n");
    _ret.append("int EXTERNAL_ID=");
    _ret.append(EXTERNAL_ID);
    _ret.append(",\n");
    _ret.append("short INHIBITION=");
    _ret.append(INHIBITION);
    _ret.append(",\n");
    _ret.append("short FIRE_MODE=");
    _ret.append(FIRE_MODE);
    _ret.append(",\n");
    _ret.append("short DEACTIVATION=");
    _ret.append(DEACTIVATION);
    _ret.append(",\n");
    _ret.append("short ZONE_ID=");
    _ret.append(ZONE_ID);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.PrdPlanHeaderStruct) {
      final itransport.PrdPlanHeaderStruct obj = (itransport.PrdPlanHeaderStruct)o;
      boolean res = true;
      do {
        res = this.PP_ID == obj.PP_ID;
        if (!res) break;
        res = this.PP == obj.PP ||
         (this.PP != null && obj.PP != null && this.PP.equals(obj.PP));
        if (!res) break;
        res = this.PP_TYPE == obj.PP_TYPE;
        if (!res) break;
        res = this.EXTERNAL_ID == obj.EXTERNAL_ID;
        if (!res) break;
        res = this.INHIBITION == obj.INHIBITION;
        if (!res) break;
        res = this.FIRE_MODE == obj.FIRE_MODE;
        if (!res) break;
        res = this.DEACTIVATION == obj.DEACTIVATION;
        if (!res) break;
        res = this.ZONE_ID == obj.ZONE_ID;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
