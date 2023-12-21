package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistEqpCmdLogStruct
 * <li> <b>Repository Id</b> IDL:itransport/HistEqpCmdLogStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HistEqpCmdLogStruct {
  ...
};
 * </pre>
 */
public final class HistEqpCmdLogStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public long DATE_TIME;
  
  public java.lang.String USER_ID;
  
  public java.lang.String IW_ID;
  
  public java.lang.String USER_PROF;
  
  public java.lang.String SYS_ID;
  
  public java.lang.String EQUIP_SITE_ID;
  
  public java.lang.String CTRL_TYPE;
  
  public java.lang.String PARA;

  public HistEqpCmdLogStruct () {
    USER_ID = "";
    IW_ID = "";
    USER_PROF = "";
    SYS_ID = "";
    EQUIP_SITE_ID = "";
    CTRL_TYPE = "";
    PARA = "";
  }

  public HistEqpCmdLogStruct (final long DATE_TIME, 
                              final java.lang.String USER_ID, 
                              final java.lang.String IW_ID, 
                              final java.lang.String USER_PROF, 
                              final java.lang.String SYS_ID, 
                              final java.lang.String EQUIP_SITE_ID, 
                              final java.lang.String CTRL_TYPE, 
                              final java.lang.String PARA) {
    this.DATE_TIME = DATE_TIME;
    this.USER_ID = USER_ID;
    this.IW_ID = IW_ID;
    this.USER_PROF = USER_PROF;
    this.SYS_ID = SYS_ID;
    this.EQUIP_SITE_ID = EQUIP_SITE_ID;
    this.CTRL_TYPE = CTRL_TYPE;
    this.PARA = PARA;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.HistEqpCmdLogStruct {");
    _ret.append("\n");
    _ret.append("long DATE_TIME=");
    _ret.append(DATE_TIME);
    _ret.append(",\n");
    _ret.append("java.lang.String USER_ID=");
    _ret.append(USER_ID != null?'\"' + USER_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String IW_ID=");
    _ret.append(IW_ID != null?'\"' + IW_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String USER_PROF=");
    _ret.append(USER_PROF != null?'\"' + USER_PROF + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String SYS_ID=");
    _ret.append(SYS_ID != null?'\"' + SYS_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String EQUIP_SITE_ID=");
    _ret.append(EQUIP_SITE_ID != null?'\"' + EQUIP_SITE_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String CTRL_TYPE=");
    _ret.append(CTRL_TYPE != null?'\"' + CTRL_TYPE + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String PARA=");
    _ret.append(PARA != null?'\"' + PARA + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.HistEqpCmdLogStruct) {
      final itransport.HistEqpCmdLogStruct obj = (itransport.HistEqpCmdLogStruct)o;
      boolean res = true;
      do {
        res = this.DATE_TIME == obj.DATE_TIME;
        if (!res) break;
        res = this.USER_ID == obj.USER_ID ||
         (this.USER_ID != null && obj.USER_ID != null && this.USER_ID.equals(obj.USER_ID));
        if (!res) break;
        res = this.IW_ID == obj.IW_ID ||
         (this.IW_ID != null && obj.IW_ID != null && this.IW_ID.equals(obj.IW_ID));
        if (!res) break;
        res = this.USER_PROF == obj.USER_PROF ||
         (this.USER_PROF != null && obj.USER_PROF != null && this.USER_PROF.equals(obj.USER_PROF));
        if (!res) break;
        res = this.SYS_ID == obj.SYS_ID ||
         (this.SYS_ID != null && obj.SYS_ID != null && this.SYS_ID.equals(obj.SYS_ID));
        if (!res) break;
        res = this.EQUIP_SITE_ID == obj.EQUIP_SITE_ID ||
         (this.EQUIP_SITE_ID != null && obj.EQUIP_SITE_ID != null && this.EQUIP_SITE_ID.equals(obj.EQUIP_SITE_ID));
        if (!res) break;
        res = this.CTRL_TYPE == obj.CTRL_TYPE ||
         (this.CTRL_TYPE != null && obj.CTRL_TYPE != null && this.CTRL_TYPE.equals(obj.CTRL_TYPE));
        if (!res) break;
        res = this.PARA == obj.PARA ||
         (this.PARA != null && obj.PARA != null && this.PARA.equals(obj.PARA));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
