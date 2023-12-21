package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EmasSystemProblemStruct
 * <li> <b>Repository Id</b> IDL:itransport/EmasSystemProblemStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EmasSystemProblemStruct {
  ...
};
 * </pre>
 */
public final class EmasSystemProblemStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String equipment_id;
  
  public short STATUS;
  
  public java.lang.String error_msg;
  
  public short bad_sys_cnt;
  
  public short NODE_CONN;

  public EmasSystemProblemStruct () {
    equipment_id = "";
    error_msg = "";
  }

  public EmasSystemProblemStruct (final java.lang.String equipment_id, 
                                  final short STATUS, 
                                  final java.lang.String error_msg, 
                                  final short bad_sys_cnt, 
                                  final short NODE_CONN) {
    this.equipment_id = equipment_id;
    this.STATUS = STATUS;
    this.error_msg = error_msg;
    this.bad_sys_cnt = bad_sys_cnt;
    this.NODE_CONN = NODE_CONN;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.EmasSystemProblemStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String equipment_id=");
    _ret.append(equipment_id != null?'\"' + equipment_id + '\"':null);
    _ret.append(",\n");
    _ret.append("short STATUS=");
    _ret.append(STATUS);
    _ret.append(",\n");
    _ret.append("java.lang.String error_msg=");
    _ret.append(error_msg != null?'\"' + error_msg + '\"':null);
    _ret.append(",\n");
    _ret.append("short bad_sys_cnt=");
    _ret.append(bad_sys_cnt);
    _ret.append(",\n");
    _ret.append("short NODE_CONN=");
    _ret.append(NODE_CONN);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.EmasSystemProblemStruct) {
      final itransport.EmasSystemProblemStruct obj = (itransport.EmasSystemProblemStruct)o;
      boolean res = true;
      do {
        res = this.equipment_id == obj.equipment_id ||
         (this.equipment_id != null && obj.equipment_id != null && this.equipment_id.equals(obj.equipment_id));
        if (!res) break;
        res = this.STATUS == obj.STATUS;
        if (!res) break;
        res = this.error_msg == obj.error_msg ||
         (this.error_msg != null && obj.error_msg != null && this.error_msg.equals(obj.error_msg));
        if (!res) break;
        res = this.bad_sys_cnt == obj.bad_sys_cnt;
        if (!res) break;
        res = this.NODE_CONN == obj.NODE_CONN;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
