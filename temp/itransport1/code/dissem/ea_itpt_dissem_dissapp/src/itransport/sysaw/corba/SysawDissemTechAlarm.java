package itransport.sysaw.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147.new/itpt_main/itpt_common_corba/idl/sysaw_tim.idl"
 * <li> <b>IDL Name</b>      ::itransport::sysaw::corba::SysawDissemTechAlarm
 * <li> <b>Repository Id</b> IDL:itransport/sysaw/corba/SysawDissemTechAlarm:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SysawDissemTechAlarm {
  ...
};
 * </pre>
 */
public final class SysawDissemTechAlarm implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String id;
  
  public boolean isHidden;
  
  public long s_dt;
  
  public long e_dt;
  
  public int node_id;
  
  public java.lang.String msg;
  
  public byte type;
  
  public java.lang.String road_name;

  public SysawDissemTechAlarm () {
    id = "";
    msg = "";
    road_name = "";
  }

  public SysawDissemTechAlarm (final java.lang.String id, 
                               final boolean isHidden, 
                               final long s_dt, 
                               final long e_dt, 
                               final int node_id, 
                               final java.lang.String msg, 
                               final byte type, 
                               final java.lang.String road_name) {
    this.id = id;
    this.isHidden = isHidden;
    this.s_dt = s_dt;
    this.e_dt = e_dt;
    this.node_id = node_id;
    this.msg = msg;
    this.type = type;
    this.road_name = road_name;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.sysaw.corba.SysawDissemTechAlarm {");
    _ret.append("\n");
    _ret.append("java.lang.String id=");
    _ret.append(id != null?'\"' + id + '\"':null);
    _ret.append(",\n");
    _ret.append("boolean isHidden=");
    _ret.append(isHidden);
    _ret.append(",\n");
    _ret.append("long s_dt=");
    _ret.append(s_dt);
    _ret.append(",\n");
    _ret.append("long e_dt=");
    _ret.append(e_dt);
    _ret.append(",\n");
    _ret.append("int node_id=");
    _ret.append(node_id);
    _ret.append(",\n");
    _ret.append("java.lang.String msg=");
    _ret.append(msg != null?'\"' + msg + '\"':null);
    _ret.append(",\n");
    _ret.append("byte type=");
    _ret.append(type);
    _ret.append(",\n");
    _ret.append("java.lang.String road_name=");
    _ret.append(road_name != null?'\"' + road_name + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.sysaw.corba.SysawDissemTechAlarm) {
      final itransport.sysaw.corba.SysawDissemTechAlarm obj = (itransport.sysaw.corba.SysawDissemTechAlarm)o;
      boolean res = true;
      do {
        res = this.id == obj.id ||
         (this.id != null && obj.id != null && this.id.equals(obj.id));
        if (!res) break;
        res = this.isHidden == obj.isHidden;
        if (!res) break;
        res = this.s_dt == obj.s_dt;
        if (!res) break;
        res = this.e_dt == obj.e_dt;
        if (!res) break;
        res = this.node_id == obj.node_id;
        if (!res) break;
        res = this.msg == obj.msg ||
         (this.msg != null && obj.msg != null && this.msg.equals(obj.msg));
        if (!res) break;
        res = this.type == obj.type;
        if (!res) break;
        res = this.road_name == obj.road_name ||
         (this.road_name != null && obj.road_name != null && this.road_name.equals(obj.road_name));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
