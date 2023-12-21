package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::JEyeCamInfoStruct
 * <li> <b>Repository Id</b> IDL:itransport/JEyeCamInfoStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct JEyeCamInfoStruct {
  ...
};
 * </pre>
 */
public final class JEyeCamInfoStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String EQT_ID;
  
  public java.lang.String EQT_NAME;
  
  public java.lang.String LOC_DESC;
  
  public java.lang.String ATC_ID;
  
  public byte ZONE_ID;

  public JEyeCamInfoStruct () {
    EQT_ID = "";
    EQT_NAME = "";
    LOC_DESC = "";
    ATC_ID = "";
  }

  public JEyeCamInfoStruct (final java.lang.String EQT_ID, 
                            final java.lang.String EQT_NAME, 
                            final java.lang.String LOC_DESC, 
                            final java.lang.String ATC_ID, 
                            final byte ZONE_ID) {
    this.EQT_ID = EQT_ID;
    this.EQT_NAME = EQT_NAME;
    this.LOC_DESC = LOC_DESC;
    this.ATC_ID = ATC_ID;
    this.ZONE_ID = ZONE_ID;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.JEyeCamInfoStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String EQT_ID=");
    _ret.append(EQT_ID != null?'\"' + EQT_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String EQT_NAME=");
    _ret.append(EQT_NAME != null?'\"' + EQT_NAME + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String LOC_DESC=");
    _ret.append(LOC_DESC != null?'\"' + LOC_DESC + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ATC_ID=");
    _ret.append(ATC_ID != null?'\"' + ATC_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("byte ZONE_ID=");
    _ret.append(ZONE_ID);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.JEyeCamInfoStruct) {
      final itransport.JEyeCamInfoStruct obj = (itransport.JEyeCamInfoStruct)o;
      boolean res = true;
      do {
        res = this.EQT_ID == obj.EQT_ID ||
         (this.EQT_ID != null && obj.EQT_ID != null && this.EQT_ID.equals(obj.EQT_ID));
        if (!res) break;
        res = this.EQT_NAME == obj.EQT_NAME ||
         (this.EQT_NAME != null && obj.EQT_NAME != null && this.EQT_NAME.equals(obj.EQT_NAME));
        if (!res) break;
        res = this.LOC_DESC == obj.LOC_DESC ||
         (this.LOC_DESC != null && obj.LOC_DESC != null && this.LOC_DESC.equals(obj.LOC_DESC));
        if (!res) break;
        res = this.ATC_ID == obj.ATC_ID ||
         (this.ATC_ID != null && obj.ATC_ID != null && this.ATC_ID.equals(obj.ATC_ID));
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
