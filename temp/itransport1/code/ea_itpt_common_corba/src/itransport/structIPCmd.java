package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structIPCmd
 * <li> <b>Repository Id</b> IDL:itransport/structIPCmd:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structIPCmd {
  ...
};
 * </pre>
 */
public final class structIPCmd implements org.omg.CORBA.portable.IDLEntity {
  
  public int cmd_id;
  
  public java.lang.String sys_id;
  
  public java.lang.String eqt_ctrl_type;
  
  public java.lang.String eqt_site_id;
  
  public java.lang.String cmd_parameter_list;
  
  public java.lang.String eqt_ope_status;
  
  public java.lang.String eqt_tagging_status;
  
  public java.lang.String cmd_status;
  
  public int ack;

  public structIPCmd () {
    sys_id = "";
    eqt_ctrl_type = "";
    eqt_site_id = "";
    cmd_parameter_list = "";
    eqt_ope_status = "";
    eqt_tagging_status = "";
    cmd_status = "";
  }

  public structIPCmd (final int cmd_id, 
                      final java.lang.String sys_id, 
                      final java.lang.String eqt_ctrl_type, 
                      final java.lang.String eqt_site_id, 
                      final java.lang.String cmd_parameter_list, 
                      final java.lang.String eqt_ope_status, 
                      final java.lang.String eqt_tagging_status, 
                      final java.lang.String cmd_status, 
                      final int ack) {
    this.cmd_id = cmd_id;
    this.sys_id = sys_id;
    this.eqt_ctrl_type = eqt_ctrl_type;
    this.eqt_site_id = eqt_site_id;
    this.cmd_parameter_list = cmd_parameter_list;
    this.eqt_ope_status = eqt_ope_status;
    this.eqt_tagging_status = eqt_tagging_status;
    this.cmd_status = cmd_status;
    this.ack = ack;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structIPCmd {");
    _ret.append("\n");
    _ret.append("int cmd_id=");
    _ret.append(cmd_id);
    _ret.append(",\n");
    _ret.append("java.lang.String sys_id=");
    _ret.append(sys_id != null?'\"' + sys_id + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String eqt_ctrl_type=");
    _ret.append(eqt_ctrl_type != null?'\"' + eqt_ctrl_type + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String eqt_site_id=");
    _ret.append(eqt_site_id != null?'\"' + eqt_site_id + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String cmd_parameter_list=");
    _ret.append(cmd_parameter_list != null?'\"' + cmd_parameter_list + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String eqt_ope_status=");
    _ret.append(eqt_ope_status != null?'\"' + eqt_ope_status + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String eqt_tagging_status=");
    _ret.append(eqt_tagging_status != null?'\"' + eqt_tagging_status + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String cmd_status=");
    _ret.append(cmd_status != null?'\"' + cmd_status + '\"':null);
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

    if (o instanceof itransport.structIPCmd) {
      final itransport.structIPCmd obj = (itransport.structIPCmd)o;
      boolean res = true;
      do {
        res = this.cmd_id == obj.cmd_id;
        if (!res) break;
        res = this.sys_id == obj.sys_id ||
         (this.sys_id != null && obj.sys_id != null && this.sys_id.equals(obj.sys_id));
        if (!res) break;
        res = this.eqt_ctrl_type == obj.eqt_ctrl_type ||
         (this.eqt_ctrl_type != null && obj.eqt_ctrl_type != null && this.eqt_ctrl_type.equals(obj.eqt_ctrl_type));
        if (!res) break;
        res = this.eqt_site_id == obj.eqt_site_id ||
         (this.eqt_site_id != null && obj.eqt_site_id != null && this.eqt_site_id.equals(obj.eqt_site_id));
        if (!res) break;
        res = this.cmd_parameter_list == obj.cmd_parameter_list ||
         (this.cmd_parameter_list != null && obj.cmd_parameter_list != null && this.cmd_parameter_list.equals(obj.cmd_parameter_list));
        if (!res) break;
        res = this.eqt_ope_status == obj.eqt_ope_status ||
         (this.eqt_ope_status != null && obj.eqt_ope_status != null && this.eqt_ope_status.equals(obj.eqt_ope_status));
        if (!res) break;
        res = this.eqt_tagging_status == obj.eqt_tagging_status ||
         (this.eqt_tagging_status != null && obj.eqt_tagging_status != null && this.eqt_tagging_status.equals(obj.eqt_tagging_status));
        if (!res) break;
        res = this.cmd_status == obj.cmd_status ||
         (this.cmd_status != null && obj.cmd_status != null && this.cmd_status.equals(obj.cmd_status));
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
