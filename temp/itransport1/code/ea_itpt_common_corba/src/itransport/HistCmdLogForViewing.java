package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistCmdLogForViewing
 * <li> <b>Repository Id</b> IDL:itransport/HistCmdLogForViewing:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HistCmdLogForViewing {
  ...
};
 * </pre>
 */
public final class HistCmdLogForViewing implements org.omg.CORBA.portable.IDLEntity {
  
  public long DATE_TIME;
  
  public java.lang.String ACTION_TYPE;
  
  public java.lang.String USER_ID;
  
  public java.lang.String IW_ID;
  
  public java.lang.String USER_PROF;
  
  public java.lang.String DESCRIPTION;

  public HistCmdLogForViewing () {
    ACTION_TYPE = "";
    USER_ID = "";
    IW_ID = "";
    USER_PROF = "";
    DESCRIPTION = "";
  }

  public HistCmdLogForViewing (final long DATE_TIME, 
                               final java.lang.String ACTION_TYPE, 
                               final java.lang.String USER_ID, 
                               final java.lang.String IW_ID, 
                               final java.lang.String USER_PROF, 
                               final java.lang.String DESCRIPTION) {
    this.DATE_TIME = DATE_TIME;
    this.ACTION_TYPE = ACTION_TYPE;
    this.USER_ID = USER_ID;
    this.IW_ID = IW_ID;
    this.USER_PROF = USER_PROF;
    this.DESCRIPTION = DESCRIPTION;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.HistCmdLogForViewing {");
    _ret.append("\n");
    _ret.append("long DATE_TIME=");
    _ret.append(DATE_TIME);
    _ret.append(",\n");
    _ret.append("java.lang.String ACTION_TYPE=");
    _ret.append(ACTION_TYPE != null?'\"' + ACTION_TYPE + '\"':null);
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
    _ret.append("java.lang.String DESCRIPTION=");
    _ret.append(DESCRIPTION != null?'\"' + DESCRIPTION + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.HistCmdLogForViewing) {
      final itransport.HistCmdLogForViewing obj = (itransport.HistCmdLogForViewing)o;
      boolean res = true;
      do {
        res = this.DATE_TIME == obj.DATE_TIME;
        if (!res) break;
        res = this.ACTION_TYPE == obj.ACTION_TYPE ||
         (this.ACTION_TYPE != null && obj.ACTION_TYPE != null && this.ACTION_TYPE.equals(obj.ACTION_TYPE));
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
        res = this.DESCRIPTION == obj.DESCRIPTION ||
         (this.DESCRIPTION != null && obj.DESCRIPTION != null && this.DESCRIPTION.equals(obj.DESCRIPTION));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
