package itransport.sysaw.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147.new/itpt_main/itpt_common_corba/idl/sysaw_tim.idl"
 * <li> <b>IDL Name</b>      ::itransport::sysaw::corba::SysawDissemIR
 * <li> <b>Repository Id</b> IDL:itransport/sysaw/corba/SysawDissemIR:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SysawDissemIR {
  ...
};
 * </pre>
 */
public final class SysawDissemIR implements org.omg.CORBA.portable.IDLEntity {
  
  public int id;
  
  public java.lang.String msg;
  
  public byte type;
  
  public boolean isHidden;
  
  public long s_dt;
  
  public long e_dt;
  
  public java.lang.String road_name;
  
  public float up_point;
  
  public float dn_point;
  
  public byte source;
  
  public byte loc_type;
  
  public byte loc_code;
  
  public java.lang.String lane_blockage;

  public SysawDissemIR () {
    msg = "";
    road_name = "";
    lane_blockage = "";
  }

  public SysawDissemIR (final int id, 
                        final java.lang.String msg, 
                        final byte type, 
                        final boolean isHidden, 
                        final long s_dt, 
                        final long e_dt, 
                        final java.lang.String road_name, 
                        final float up_point, 
                        final float dn_point, 
                        final byte source, 
                        final byte loc_type, 
                        final byte loc_code, 
                        final java.lang.String lane_blockage) {
    this.id = id;
    this.msg = msg;
    this.type = type;
    this.isHidden = isHidden;
    this.s_dt = s_dt;
    this.e_dt = e_dt;
    this.road_name = road_name;
    this.up_point = up_point;
    this.dn_point = dn_point;
    this.source = source;
    this.loc_type = loc_type;
    this.loc_code = loc_code;
    this.lane_blockage = lane_blockage;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.sysaw.corba.SysawDissemIR {");
    _ret.append("\n");
    _ret.append("int id=");
    _ret.append(id);
    _ret.append(",\n");
    _ret.append("java.lang.String msg=");
    _ret.append(msg != null?'\"' + msg + '\"':null);
    _ret.append(",\n");
    _ret.append("byte type=");
    _ret.append(type);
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
    _ret.append("java.lang.String road_name=");
    _ret.append(road_name != null?'\"' + road_name + '\"':null);
    _ret.append(",\n");
    _ret.append("float up_point=");
    _ret.append(up_point);
    _ret.append(",\n");
    _ret.append("float dn_point=");
    _ret.append(dn_point);
    _ret.append(",\n");
    _ret.append("byte source=");
    _ret.append(source);
    _ret.append(",\n");
    _ret.append("byte loc_type=");
    _ret.append(loc_type);
    _ret.append(",\n");
    _ret.append("byte loc_code=");
    _ret.append(loc_code);
    _ret.append(",\n");
    _ret.append("java.lang.String lane_blockage=");
    _ret.append(lane_blockage != null?'\"' + lane_blockage + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.sysaw.corba.SysawDissemIR) {
      final itransport.sysaw.corba.SysawDissemIR obj = (itransport.sysaw.corba.SysawDissemIR)o;
      boolean res = true;
      do {
        res = this.id == obj.id;
        if (!res) break;
        res = this.msg == obj.msg ||
         (this.msg != null && obj.msg != null && this.msg.equals(obj.msg));
        if (!res) break;
        res = this.type == obj.type;
        if (!res) break;
        res = this.isHidden == obj.isHidden;
        if (!res) break;
        res = this.s_dt == obj.s_dt;
        if (!res) break;
        res = this.e_dt == obj.e_dt;
        if (!res) break;
        res = this.road_name == obj.road_name ||
         (this.road_name != null && obj.road_name != null && this.road_name.equals(obj.road_name));
        if (!res) break;
        res = this.up_point == obj.up_point;
        if (!res) break;
        res = this.dn_point == obj.dn_point;
        if (!res) break;
        res = this.source == obj.source;
        if (!res) break;
        res = this.loc_type == obj.loc_type;
        if (!res) break;
        res = this.loc_code == obj.loc_code;
        if (!res) break;
        res = this.lane_blockage == obj.lane_blockage ||
         (this.lane_blockage != null && obj.lane_blockage != null && this.lane_blockage.equals(obj.lane_blockage));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
