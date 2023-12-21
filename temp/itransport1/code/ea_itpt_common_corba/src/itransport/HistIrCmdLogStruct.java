package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistIrCmdLogStruct
 * <li> <b>Repository Id</b> IDL:itransport/HistIrCmdLogStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HistIrCmdLogStruct {
  ...
};
 * </pre>
 */
public final class HistIrCmdLogStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public long DATE_TIME;
  
  public java.lang.String USER_ID;
  
  public java.lang.String IW_ID;
  
  public java.lang.String USER_PROF;
  
  public java.lang.String CMD_TYPE;
  
  public java.lang.String IR_ID;
  
  public java.lang.String ELS_ID;
  
  public java.lang.String IR_LOC_TYPE;
  
  public java.lang.String IP_ID;

  public HistIrCmdLogStruct () {
    USER_ID = "";
    IW_ID = "";
    USER_PROF = "";
    CMD_TYPE = "";
    IR_ID = "";
    ELS_ID = "";
    IR_LOC_TYPE = "";
    IP_ID = "";
  }

  public HistIrCmdLogStruct (final long DATE_TIME, 
                             final java.lang.String USER_ID, 
                             final java.lang.String IW_ID, 
                             final java.lang.String USER_PROF, 
                             final java.lang.String CMD_TYPE, 
                             final java.lang.String IR_ID, 
                             final java.lang.String ELS_ID, 
                             final java.lang.String IR_LOC_TYPE, 
                             final java.lang.String IP_ID) {
    this.DATE_TIME = DATE_TIME;
    this.USER_ID = USER_ID;
    this.IW_ID = IW_ID;
    this.USER_PROF = USER_PROF;
    this.CMD_TYPE = CMD_TYPE;
    this.IR_ID = IR_ID;
    this.ELS_ID = ELS_ID;
    this.IR_LOC_TYPE = IR_LOC_TYPE;
    this.IP_ID = IP_ID;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.HistIrCmdLogStruct {");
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
    _ret.append("java.lang.String CMD_TYPE=");
    _ret.append(CMD_TYPE != null?'\"' + CMD_TYPE + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String IR_ID=");
    _ret.append(IR_ID != null?'\"' + IR_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ELS_ID=");
    _ret.append(ELS_ID != null?'\"' + ELS_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String IR_LOC_TYPE=");
    _ret.append(IR_LOC_TYPE != null?'\"' + IR_LOC_TYPE + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String IP_ID=");
    _ret.append(IP_ID != null?'\"' + IP_ID + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.HistIrCmdLogStruct) {
      final itransport.HistIrCmdLogStruct obj = (itransport.HistIrCmdLogStruct)o;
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
        res = this.CMD_TYPE == obj.CMD_TYPE ||
         (this.CMD_TYPE != null && obj.CMD_TYPE != null && this.CMD_TYPE.equals(obj.CMD_TYPE));
        if (!res) break;
        res = this.IR_ID == obj.IR_ID ||
         (this.IR_ID != null && obj.IR_ID != null && this.IR_ID.equals(obj.IR_ID));
        if (!res) break;
        res = this.ELS_ID == obj.ELS_ID ||
         (this.ELS_ID != null && obj.ELS_ID != null && this.ELS_ID.equals(obj.ELS_ID));
        if (!res) break;
        res = this.IR_LOC_TYPE == obj.IR_LOC_TYPE ||
         (this.IR_LOC_TYPE != null && obj.IR_LOC_TYPE != null && this.IR_LOC_TYPE.equals(obj.IR_LOC_TYPE));
        if (!res) break;
        res = this.IP_ID == obj.IP_ID ||
         (this.IP_ID != null && obj.IP_ID != null && this.IP_ID.equals(obj.IP_ID));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
