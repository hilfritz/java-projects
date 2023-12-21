package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistOpeCmdLogStruct
 * <li> <b>Repository Id</b> IDL:itransport/HistOpeCmdLogStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HistOpeCmdLogStruct {
  ...
};
 * </pre>
 */
public final class HistOpeCmdLogStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public long DATE_TIME;
  
  public java.lang.String USER_ID;
  
  public java.lang.String IW_ID;
  
  public java.lang.String USER_PROF;
  
  public java.lang.String CMD_TYPE;
  
  public java.lang.String CMD_KEY;
  
  public java.lang.String CMD_PARA;

  public HistOpeCmdLogStruct () {
    USER_ID = "";
    IW_ID = "";
    USER_PROF = "";
    CMD_TYPE = "";
    CMD_KEY = "";
    CMD_PARA = "";
  }

  public HistOpeCmdLogStruct (final long DATE_TIME, 
                              final java.lang.String USER_ID, 
                              final java.lang.String IW_ID, 
                              final java.lang.String USER_PROF, 
                              final java.lang.String CMD_TYPE, 
                              final java.lang.String CMD_KEY, 
                              final java.lang.String CMD_PARA) {
    this.DATE_TIME = DATE_TIME;
    this.USER_ID = USER_ID;
    this.IW_ID = IW_ID;
    this.USER_PROF = USER_PROF;
    this.CMD_TYPE = CMD_TYPE;
    this.CMD_KEY = CMD_KEY;
    this.CMD_PARA = CMD_PARA;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.HistOpeCmdLogStruct {");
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
    _ret.append("java.lang.String CMD_KEY=");
    _ret.append(CMD_KEY != null?'\"' + CMD_KEY + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String CMD_PARA=");
    _ret.append(CMD_PARA != null?'\"' + CMD_PARA + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.HistOpeCmdLogStruct) {
      final itransport.HistOpeCmdLogStruct obj = (itransport.HistOpeCmdLogStruct)o;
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
        res = this.CMD_KEY == obj.CMD_KEY ||
         (this.CMD_KEY != null && obj.CMD_KEY != null && this.CMD_KEY.equals(obj.CMD_KEY));
        if (!res) break;
        res = this.CMD_PARA == obj.CMD_PARA ||
         (this.CMD_PARA != null && obj.CMD_PARA != null && this.CMD_PARA.equals(obj.CMD_PARA));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
