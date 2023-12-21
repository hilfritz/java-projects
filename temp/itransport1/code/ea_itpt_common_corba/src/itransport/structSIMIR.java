package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structSIMIR
 * <li> <b>Repository Id</b> IDL:itransport/structSIMIR:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structSIMIR {
  ...
};
 * </pre>
 */
public final class structSIMIR implements org.omg.CORBA.portable.IDLEntity {
  
  public int id;
  
  public byte type;
  
  public long sdt_date;
  
  public long edt_date;
  
  public float up_point;
  
  public float dn_point;
  
  public int up_link_id;
  
  public int dn_link_id;
  
  public int up_node_id;
  
  public int dn_node_id;
  
  public byte loc_type;
  
  public byte loc_code;
  
  public java.lang.String road_name;
  
  public byte veri_state;
  
  public java.lang.String lane_blockage;
  
  public float dist_to_link_upnode;
  
  public boolean congt_status;
  
  public long congt_sdt_date;
  
  public long congt_edt_date;
  
  public float q_end_point;
  
  public long time_of_removal;
  
  public byte type_detail;
  
  public byte visibility;
  
  public byte dir;
  
  public java.lang.String loc_detail;
  
  public int cause;
  
  public int display_link_id;
  
  public int nb_of_veh;
  
  public int important;

  public structSIMIR () {
    road_name = "";
    lane_blockage = "";
    loc_detail = "";
  }

  public structSIMIR (final int id, 
                      final byte type, 
                      final long sdt_date, 
                      final long edt_date, 
                      final float up_point, 
                      final float dn_point, 
                      final int up_link_id, 
                      final int dn_link_id, 
                      final int up_node_id, 
                      final int dn_node_id, 
                      final byte loc_type, 
                      final byte loc_code, 
                      final java.lang.String road_name, 
                      final byte veri_state, 
                      final java.lang.String lane_blockage, 
                      final float dist_to_link_upnode, 
                      final boolean congt_status, 
                      final long congt_sdt_date, 
                      final long congt_edt_date, 
                      final float q_end_point, 
                      final long time_of_removal, 
                      final byte type_detail, 
                      final byte visibility, 
                      final byte dir, 
                      final java.lang.String loc_detail, 
                      final int cause, 
                      final int display_link_id, 
                      final int nb_of_veh, 
                      final int important) {
    this.id = id;
    this.type = type;
    this.sdt_date = sdt_date;
    this.edt_date = edt_date;
    this.up_point = up_point;
    this.dn_point = dn_point;
    this.up_link_id = up_link_id;
    this.dn_link_id = dn_link_id;
    this.up_node_id = up_node_id;
    this.dn_node_id = dn_node_id;
    this.loc_type = loc_type;
    this.loc_code = loc_code;
    this.road_name = road_name;
    this.veri_state = veri_state;
    this.lane_blockage = lane_blockage;
    this.dist_to_link_upnode = dist_to_link_upnode;
    this.congt_status = congt_status;
    this.congt_sdt_date = congt_sdt_date;
    this.congt_edt_date = congt_edt_date;
    this.q_end_point = q_end_point;
    this.time_of_removal = time_of_removal;
    this.type_detail = type_detail;
    this.visibility = visibility;
    this.dir = dir;
    this.loc_detail = loc_detail;
    this.cause = cause;
    this.display_link_id = display_link_id;
    this.nb_of_veh = nb_of_veh;
    this.important = important;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structSIMIR {");
    _ret.append("\n");
    _ret.append("int id=");
    _ret.append(id);
    _ret.append(",\n");
    _ret.append("byte type=");
    _ret.append(type);
    _ret.append(",\n");
    _ret.append("long sdt_date=");
    _ret.append(sdt_date);
    _ret.append(",\n");
    _ret.append("long edt_date=");
    _ret.append(edt_date);
    _ret.append(",\n");
    _ret.append("float up_point=");
    _ret.append(up_point);
    _ret.append(",\n");
    _ret.append("float dn_point=");
    _ret.append(dn_point);
    _ret.append(",\n");
    _ret.append("int up_link_id=");
    _ret.append(up_link_id);
    _ret.append(",\n");
    _ret.append("int dn_link_id=");
    _ret.append(dn_link_id);
    _ret.append(",\n");
    _ret.append("int up_node_id=");
    _ret.append(up_node_id);
    _ret.append(",\n");
    _ret.append("int dn_node_id=");
    _ret.append(dn_node_id);
    _ret.append(",\n");
    _ret.append("byte loc_type=");
    _ret.append(loc_type);
    _ret.append(",\n");
    _ret.append("byte loc_code=");
    _ret.append(loc_code);
    _ret.append(",\n");
    _ret.append("java.lang.String road_name=");
    _ret.append(road_name != null?'\"' + road_name + '\"':null);
    _ret.append(",\n");
    _ret.append("byte veri_state=");
    _ret.append(veri_state);
    _ret.append(",\n");
    _ret.append("java.lang.String lane_blockage=");
    _ret.append(lane_blockage != null?'\"' + lane_blockage + '\"':null);
    _ret.append(",\n");
    _ret.append("float dist_to_link_upnode=");
    _ret.append(dist_to_link_upnode);
    _ret.append(",\n");
    _ret.append("boolean congt_status=");
    _ret.append(congt_status);
    _ret.append(",\n");
    _ret.append("long congt_sdt_date=");
    _ret.append(congt_sdt_date);
    _ret.append(",\n");
    _ret.append("long congt_edt_date=");
    _ret.append(congt_edt_date);
    _ret.append(",\n");
    _ret.append("float q_end_point=");
    _ret.append(q_end_point);
    _ret.append(",\n");
    _ret.append("long time_of_removal=");
    _ret.append(time_of_removal);
    _ret.append(",\n");
    _ret.append("byte type_detail=");
    _ret.append(type_detail);
    _ret.append(",\n");
    _ret.append("byte visibility=");
    _ret.append(visibility);
    _ret.append(",\n");
    _ret.append("byte dir=");
    _ret.append(dir);
    _ret.append(",\n");
    _ret.append("java.lang.String loc_detail=");
    _ret.append(loc_detail != null?'\"' + loc_detail + '\"':null);
    _ret.append(",\n");
    _ret.append("int cause=");
    _ret.append(cause);
    _ret.append(",\n");
    _ret.append("int display_link_id=");
    _ret.append(display_link_id);
    _ret.append(",\n");
    _ret.append("int nb_of_veh=");
    _ret.append(nb_of_veh);
    _ret.append(",\n");
    _ret.append("int important=");
    _ret.append(important);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.structSIMIR) {
      final itransport.structSIMIR obj = (itransport.structSIMIR)o;
      boolean res = true;
      do {
        res = this.id == obj.id;
        if (!res) break;
        res = this.type == obj.type;
        if (!res) break;
        res = this.sdt_date == obj.sdt_date;
        if (!res) break;
        res = this.edt_date == obj.edt_date;
        if (!res) break;
        res = this.up_point == obj.up_point;
        if (!res) break;
        res = this.dn_point == obj.dn_point;
        if (!res) break;
        res = this.up_link_id == obj.up_link_id;
        if (!res) break;
        res = this.dn_link_id == obj.dn_link_id;
        if (!res) break;
        res = this.up_node_id == obj.up_node_id;
        if (!res) break;
        res = this.dn_node_id == obj.dn_node_id;
        if (!res) break;
        res = this.loc_type == obj.loc_type;
        if (!res) break;
        res = this.loc_code == obj.loc_code;
        if (!res) break;
        res = this.road_name == obj.road_name ||
         (this.road_name != null && obj.road_name != null && this.road_name.equals(obj.road_name));
        if (!res) break;
        res = this.veri_state == obj.veri_state;
        if (!res) break;
        res = this.lane_blockage == obj.lane_blockage ||
         (this.lane_blockage != null && obj.lane_blockage != null && this.lane_blockage.equals(obj.lane_blockage));
        if (!res) break;
        res = this.dist_to_link_upnode == obj.dist_to_link_upnode;
        if (!res) break;
        res = this.congt_status == obj.congt_status;
        if (!res) break;
        res = this.congt_sdt_date == obj.congt_sdt_date;
        if (!res) break;
        res = this.congt_edt_date == obj.congt_edt_date;
        if (!res) break;
        res = this.q_end_point == obj.q_end_point;
        if (!res) break;
        res = this.time_of_removal == obj.time_of_removal;
        if (!res) break;
        res = this.type_detail == obj.type_detail;
        if (!res) break;
        res = this.visibility == obj.visibility;
        if (!res) break;
        res = this.dir == obj.dir;
        if (!res) break;
        res = this.loc_detail == obj.loc_detail ||
         (this.loc_detail != null && obj.loc_detail != null && this.loc_detail.equals(obj.loc_detail));
        if (!res) break;
        res = this.cause == obj.cause;
        if (!res) break;
        res = this.display_link_id == obj.display_link_id;
        if (!res) break;
        res = this.nb_of_veh == obj.nb_of_veh;
        if (!res) break;
        res = this.important == obj.important;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
