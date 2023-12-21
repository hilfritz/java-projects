package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PPCmdStruct
 * <li> <b>Repository Id</b> IDL:itransport/PPCmdStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PPCmdStruct {
  ...
};
 * </pre>
 */
public final class PPCmdStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public int CMD_ID;
  
  public java.lang.String SYS_ID;
  
  public java.lang.String CTRL_TYPE;
  
  public java.lang.String EQT_SITE_ID;
  
  public java.lang.String CMD_PARA;
  
  public short CONFIRM;
  
  public int ack;

  public PPCmdStruct () {
    SYS_ID = "";
    CTRL_TYPE = "";
    EQT_SITE_ID = "";
    CMD_PARA = "";
  }

  public PPCmdStruct (final int CMD_ID, 
                      final java.lang.String SYS_ID, 
                      final java.lang.String CTRL_TYPE, 
                      final java.lang.String EQT_SITE_ID, 
                      final java.lang.String CMD_PARA, 
                      final short CONFIRM, 
                      final int ack) {
    this.CMD_ID = CMD_ID;
    this.SYS_ID = SYS_ID;
    this.CTRL_TYPE = CTRL_TYPE;
    this.EQT_SITE_ID = EQT_SITE_ID;
    this.CMD_PARA = CMD_PARA;
    this.CONFIRM = CONFIRM;
    this.ack = ack;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.PPCmdStruct {");
    _ret.append("\n");
    _ret.append("int CMD_ID=");
    _ret.append(CMD_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String SYS_ID=");
    _ret.append(SYS_ID != null?'\"' + SYS_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String CTRL_TYPE=");
    _ret.append(CTRL_TYPE != null?'\"' + CTRL_TYPE + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String EQT_SITE_ID=");
    _ret.append(EQT_SITE_ID != null?'\"' + EQT_SITE_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String CMD_PARA=");
    _ret.append(CMD_PARA != null?'\"' + CMD_PARA + '\"':null);
    _ret.append(",\n");
    _ret.append("short CONFIRM=");
    _ret.append(CONFIRM);
    _ret.append(",\n");
    _ret.append("int ack=");
    _ret.append(ack);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.PPCmdStruct) {
      final itransport.PPCmdStruct obj = (itransport.PPCmdStruct)o;
      boolean res = true;
      do {
        res = this.CMD_ID == obj.CMD_ID;
        if (!res) break;
        res = this.SYS_ID == obj.SYS_ID ||
         (this.SYS_ID != null && obj.SYS_ID != null && this.SYS_ID.equals(obj.SYS_ID));
        if (!res) break;
        res = this.CTRL_TYPE == obj.CTRL_TYPE ||
         (this.CTRL_TYPE != null && obj.CTRL_TYPE != null && this.CTRL_TYPE.equals(obj.CTRL_TYPE));
        if (!res) break;
        res = this.EQT_SITE_ID == obj.EQT_SITE_ID ||
         (this.EQT_SITE_ID != null && obj.EQT_SITE_ID != null && this.EQT_SITE_ID.equals(obj.EQT_SITE_ID));
        if (!res) break;
        res = this.CMD_PARA == obj.CMD_PARA ||
         (this.CMD_PARA != null && obj.CMD_PARA != null && this.CMD_PARA.equals(obj.CMD_PARA));
        if (!res) break;
        res = this.CONFIRM == obj.CONFIRM;
        if (!res) break;
        res = this.ack == obj.ack;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
