package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SystemProblemStruct
 * <li> <b>Repository Id</b> IDL:itransport/SystemProblemStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SystemProblemStruct {
  ...
};
 * </pre>
 */
public final class SystemProblemStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String SYS_ID;
  
  public short STATUS;
  
  public java.lang.String error_msg;
  
  public short bad_sys_cnt;

  public SystemProblemStruct () {
    SYS_ID = "";
    error_msg = "";
  }

  public SystemProblemStruct (final java.lang.String SYS_ID, 
                              final short STATUS, 
                              final java.lang.String error_msg, 
                              final short bad_sys_cnt) {
    this.SYS_ID = SYS_ID;
    this.STATUS = STATUS;
    this.error_msg = error_msg;
    this.bad_sys_cnt = bad_sys_cnt;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SystemProblemStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String SYS_ID=");
    _ret.append(SYS_ID != null?'\"' + SYS_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("short STATUS=");
    _ret.append(STATUS);
    _ret.append(",\n");
    _ret.append("java.lang.String error_msg=");
    _ret.append(error_msg != null?'\"' + error_msg + '\"':null);
    _ret.append(",\n");
    _ret.append("short bad_sys_cnt=");
    _ret.append(bad_sys_cnt);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SystemProblemStruct) {
      final itransport.SystemProblemStruct obj = (itransport.SystemProblemStruct)o;
      boolean res = true;
      do {
        res = this.SYS_ID == obj.SYS_ID ||
         (this.SYS_ID != null && obj.SYS_ID != null && this.SYS_ID.equals(obj.SYS_ID));
        if (!res) break;
        res = this.STATUS == obj.STATUS;
        if (!res) break;
        res = this.error_msg == obj.error_msg ||
         (this.error_msg != null && obj.error_msg != null && this.error_msg.equals(obj.error_msg));
        if (!res) break;
        res = this.bad_sys_cnt == obj.bad_sys_cnt;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
