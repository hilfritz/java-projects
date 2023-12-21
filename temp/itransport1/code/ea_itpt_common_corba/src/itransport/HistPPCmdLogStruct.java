package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistPPCmdLogStruct
 * <li> <b>Repository Id</b> IDL:itransport/HistPPCmdLogStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HistPPCmdLogStruct {
  ...
};
 * </pre>
 */
public final class HistPPCmdLogStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public long DATE_TIME;
  
  public java.lang.String USER_ID;
  
  public java.lang.String IW_ID;
  
  public java.lang.String USER_PROF;
  
  public java.lang.String CMD_TYPE;
  
  public java.lang.String PP_ID;
  
  public java.lang.String PP_TYPE;

  public HistPPCmdLogStruct () {
    USER_ID = "";
    IW_ID = "";
    USER_PROF = "";
    CMD_TYPE = "";
    PP_ID = "";
    PP_TYPE = "";
  }

  public HistPPCmdLogStruct (final long DATE_TIME, 
                             final java.lang.String USER_ID, 
                             final java.lang.String IW_ID, 
                             final java.lang.String USER_PROF, 
                             final java.lang.String CMD_TYPE, 
                             final java.lang.String PP_ID, 
                             final java.lang.String PP_TYPE) {
    this.DATE_TIME = DATE_TIME;
    this.USER_ID = USER_ID;
    this.IW_ID = IW_ID;
    this.USER_PROF = USER_PROF;
    this.CMD_TYPE = CMD_TYPE;
    this.PP_ID = PP_ID;
    this.PP_TYPE = PP_TYPE;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.HistPPCmdLogStruct {");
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
    _ret.append("java.lang.String PP_ID=");
    _ret.append(PP_ID != null?'\"' + PP_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String PP_TYPE=");
    _ret.append(PP_TYPE != null?'\"' + PP_TYPE + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.HistPPCmdLogStruct) {
      final itransport.HistPPCmdLogStruct obj = (itransport.HistPPCmdLogStruct)o;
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
        res = this.PP_ID == obj.PP_ID ||
         (this.PP_ID != null && obj.PP_ID != null && this.PP_ID.equals(obj.PP_ID));
        if (!res) break;
        res = this.PP_TYPE == obj.PP_TYPE ||
         (this.PP_TYPE != null && obj.PP_TYPE != null && this.PP_TYPE.equals(obj.PP_TYPE));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
