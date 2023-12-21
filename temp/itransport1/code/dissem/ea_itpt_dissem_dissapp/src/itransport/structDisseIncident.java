package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/RP147_WORKSPACE/ea_main_CR/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structDisseIncident
 * <li> <b>Repository Id</b> IDL:itransport/structDisseIncident:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structDisseIncident {
  ...
};
 * </pre>
 */
public final class structDisseIncident implements org.omg.CORBA.portable.IDLEntity {
  
  public int id;
  
  public byte zone_id;
  
  public byte type;
  
  public long sdt_date;
  
  public long edt_date;
  
  public byte dir;
  
  public java.lang.String road_name;
  
  public float up_point;
  
  public float dn_point;
  
  public int up_link_id;
  
  public int dn_link_id;
  
  public double start_x_coor;
  
  public double start_y_coor;
  
  public double end_x_coor;
  
  public double end_y_coor;
  
  public int up_node_id;
  
  public int dn_node_id;
  
  public java.lang.String up_node_desc;
  
  public java.lang.String dn_node_desc;
  
  public int dist_to_upnode;
  
  public byte loc_type;
  
  public byte loc_code;
  
  public java.lang.String loc_detail;
  
  public java.lang.String lane_blockage;
  
  public byte source;
  
  public boolean congt_status;
  
  public long congt_sdt_date;
  
  public long congt_edt_date;
  
  public float q_end_point;
  
  public double q_end_x_coor;
  
  public double q_end_y_coor;
  
  public long time_of_removal;
  
  public byte type_detail;
  
  public int fatal_no;
  
  public int serious_no;
  
  public int slight_no;
  
  public java.lang.String comments;
  
  public byte veri_state;
  
  public long dispatch_vrs;
  
  public long dispatch_ltm;
  
  public int display_link_id;
  
  public int nb_of_veh;
  
  public int important;
  
  public int up_site_id;
  
  public int dn_site_id;
  
  public int cause;
  
  public float dist_to_link_upnode;
  
  public java.lang.String congEndLocation;
  
  public java.lang.String other_source;
  
  public java.lang.String cam_id;
  
  public double max_q_length;
  
  public double tunnel_x;
  
  public double tunnel_y;
  
  public java.lang.String fax_comments;

  public structDisseIncident () {
    road_name = "";
    up_node_desc = "";
    dn_node_desc = "";
    loc_detail = "";
    lane_blockage = "";
    comments = "";
    congEndLocation = "";
    other_source = "";
    cam_id = "";
    fax_comments = "";
  }

  public structDisseIncident (final int id, 
                              final byte zone_id, 
                              final byte type, 
                              final long sdt_date, 
                              final long edt_date, 
                              final byte dir, 
                              final java.lang.String road_name, 
                              final float up_point, 
                              final float dn_point, 
                              final int up_link_id, 
                              final int dn_link_id, 
                              final double start_x_coor, 
                              final double start_y_coor, 
                              final double end_x_coor, 
                              final double end_y_coor, 
                              final int up_node_id, 
                              final int dn_node_id, 
                              final java.lang.String up_node_desc, 
                              final java.lang.String dn_node_desc, 
                              final int dist_to_upnode, 
                              final byte loc_type, 
                              final byte loc_code, 
                              final java.lang.String loc_detail, 
                              final java.lang.String lane_blockage, 
                              final byte source, 
                              final boolean congt_status, 
                              final long congt_sdt_date, 
                              final long congt_edt_date, 
                              final float q_end_point, 
                              final double q_end_x_coor, 
                              final double q_end_y_coor, 
                              final long time_of_removal, 
                              final byte type_detail, 
                              final int fatal_no, 
                              final int serious_no, 
                              final int slight_no, 
                              final java.lang.String comments, 
                              final byte veri_state, 
                              final long dispatch_vrs, 
                              final long dispatch_ltm, 
                              final int display_link_id, 
                              final int nb_of_veh, 
                              final int important, 
                              final int up_site_id, 
                              final int dn_site_id, 
                              final int cause, 
                              final float dist_to_link_upnode, 
                              final java.lang.String congEndLocation, 
                              final java.lang.String other_source, 
                              final java.lang.String cam_id, 
                              final double max_q_length, 
                              final double tunnel_x, 
                              final double tunnel_y, 
                              final java.lang.String fax_comments) {
    this.id = id;
    this.zone_id = zone_id;
    this.type = type;
    this.sdt_date = sdt_date;
    this.edt_date = edt_date;
    this.dir = dir;
    this.road_name = road_name;
    this.up_point = up_point;
    this.dn_point = dn_point;
    this.up_link_id = up_link_id;
    this.dn_link_id = dn_link_id;
    this.start_x_coor = start_x_coor;
    this.start_y_coor = start_y_coor;
    this.end_x_coor = end_x_coor;
    this.end_y_coor = end_y_coor;
    this.up_node_id = up_node_id;
    this.dn_node_id = dn_node_id;
    this.up_node_desc = up_node_desc;
    this.dn_node_desc = dn_node_desc;
    this.dist_to_upnode = dist_to_upnode;
    this.loc_type = loc_type;
    this.loc_code = loc_code;
    this.loc_detail = loc_detail;
    this.lane_blockage = lane_blockage;
    this.source = source;
    this.congt_status = congt_status;
    this.congt_sdt_date = congt_sdt_date;
    this.congt_edt_date = congt_edt_date;
    this.q_end_point = q_end_point;
    this.q_end_x_coor = q_end_x_coor;
    this.q_end_y_coor = q_end_y_coor;
    this.time_of_removal = time_of_removal;
    this.type_detail = type_detail;
    this.fatal_no = fatal_no;
    this.serious_no = serious_no;
    this.slight_no = slight_no;
    this.comments = comments;
    this.veri_state = veri_state;
    this.dispatch_vrs = dispatch_vrs;
    this.dispatch_ltm = dispatch_ltm;
    this.display_link_id = display_link_id;
    this.nb_of_veh = nb_of_veh;
    this.important = important;
    this.up_site_id = up_site_id;
    this.dn_site_id = dn_site_id;
    this.cause = cause;
    this.dist_to_link_upnode = dist_to_link_upnode;
    this.congEndLocation = congEndLocation;
    this.other_source = other_source;
    this.cam_id = cam_id;
    this.max_q_length = max_q_length;
    this.tunnel_x = tunnel_x;
    this.tunnel_y = tunnel_y;
    this.fax_comments = fax_comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structDisseIncident {");
    _ret.append("\n");
    _ret.append("int id=");
    _ret.append(id);
    _ret.append(",\n");
    _ret.append("byte zone_id=");
    _ret.append(zone_id);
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
    _ret.append("byte dir=");
    _ret.append(dir);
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
    _ret.append("int up_link_id=");
    _ret.append(up_link_id);
    _ret.append(",\n");
    _ret.append("int dn_link_id=");
    _ret.append(dn_link_id);
    _ret.append(",\n");
    _ret.append("double start_x_coor=");
    _ret.append(start_x_coor);
    _ret.append(",\n");
    _ret.append("double start_y_coor=");
    _ret.append(start_y_coor);
    _ret.append(",\n");
    _ret.append("double end_x_coor=");
    _ret.append(end_x_coor);
    _ret.append(",\n");
    _ret.append("double end_y_coor=");
    _ret.append(end_y_coor);
    _ret.append(",\n");
    _ret.append("int up_node_id=");
    _ret.append(up_node_id);
    _ret.append(",\n");
    _ret.append("int dn_node_id=");
    _ret.append(dn_node_id);
    _ret.append(",\n");
    _ret.append("java.lang.String up_node_desc=");
    _ret.append(up_node_desc != null?'\"' + up_node_desc + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String dn_node_desc=");
    _ret.append(dn_node_desc != null?'\"' + dn_node_desc + '\"':null);
    _ret.append(",\n");
    _ret.append("int dist_to_upnode=");
    _ret.append(dist_to_upnode);
    _ret.append(",\n");
    _ret.append("byte loc_type=");
    _ret.append(loc_type);
    _ret.append(",\n");
    _ret.append("byte loc_code=");
    _ret.append(loc_code);
    _ret.append(",\n");
    _ret.append("java.lang.String loc_detail=");
    _ret.append(loc_detail != null?'\"' + loc_detail + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String lane_blockage=");
    _ret.append(lane_blockage != null?'\"' + lane_blockage + '\"':null);
    _ret.append(",\n");
    _ret.append("byte source=");
    _ret.append(source);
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
    _ret.append("double q_end_x_coor=");
    _ret.append(q_end_x_coor);
    _ret.append(",\n");
    _ret.append("double q_end_y_coor=");
    _ret.append(q_end_y_coor);
    _ret.append(",\n");
    _ret.append("long time_of_removal=");
    _ret.append(time_of_removal);
    _ret.append(",\n");
    _ret.append("byte type_detail=");
    _ret.append(type_detail);
    _ret.append(",\n");
    _ret.append("int fatal_no=");
    _ret.append(fatal_no);
    _ret.append(",\n");
    _ret.append("int serious_no=");
    _ret.append(serious_no);
    _ret.append(",\n");
    _ret.append("int slight_no=");
    _ret.append(slight_no);
    _ret.append(",\n");
    _ret.append("java.lang.String comments=");
    _ret.append(comments != null?'\"' + comments + '\"':null);
    _ret.append(",\n");
    _ret.append("byte veri_state=");
    _ret.append(veri_state);
    _ret.append(",\n");
    _ret.append("long dispatch_vrs=");
    _ret.append(dispatch_vrs);
    _ret.append(",\n");
    _ret.append("long dispatch_ltm=");
    _ret.append(dispatch_ltm);
    _ret.append(",\n");
    _ret.append("int display_link_id=");
    _ret.append(display_link_id);
    _ret.append(",\n");
    _ret.append("int nb_of_veh=");
    _ret.append(nb_of_veh);
    _ret.append(",\n");
    _ret.append("int important=");
    _ret.append(important);
    _ret.append(",\n");
    _ret.append("int up_site_id=");
    _ret.append(up_site_id);
    _ret.append(",\n");
    _ret.append("int dn_site_id=");
    _ret.append(dn_site_id);
    _ret.append(",\n");
    _ret.append("int cause=");
    _ret.append(cause);
    _ret.append(",\n");
    _ret.append("float dist_to_link_upnode=");
    _ret.append(dist_to_link_upnode);
    _ret.append(",\n");
    _ret.append("java.lang.String congEndLocation=");
    _ret.append(congEndLocation != null?'\"' + congEndLocation + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String other_source=");
    _ret.append(other_source != null?'\"' + other_source + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String cam_id=");
    _ret.append(cam_id != null?'\"' + cam_id + '\"':null);
    _ret.append(",\n");
    _ret.append("double max_q_length=");
    _ret.append(max_q_length);
    _ret.append(",\n");
    _ret.append("double tunnel_x=");
    _ret.append(tunnel_x);
    _ret.append(",\n");
    _ret.append("double tunnel_y=");
    _ret.append(tunnel_y);
    _ret.append(",\n");
    _ret.append("java.lang.String fax_comments=");
    _ret.append(fax_comments != null?'\"' + fax_comments + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.structDisseIncident) {
      final itransport.structDisseIncident obj = (itransport.structDisseIncident)o;
      boolean res = true;
      do {
        res = this.id == obj.id;
        if (!res) break;
        res = this.zone_id == obj.zone_id;
        if (!res) break;
        res = this.type == obj.type;
        if (!res) break;
        res = this.sdt_date == obj.sdt_date;
        if (!res) break;
        res = this.edt_date == obj.edt_date;
        if (!res) break;
        res = this.dir == obj.dir;
        if (!res) break;
        res = this.road_name == obj.road_name ||
         (this.road_name != null && obj.road_name != null && this.road_name.equals(obj.road_name));
        if (!res) break;
        res = this.up_point == obj.up_point;
        if (!res) break;
        res = this.dn_point == obj.dn_point;
        if (!res) break;
        res = this.up_link_id == obj.up_link_id;
        if (!res) break;
        res = this.dn_link_id == obj.dn_link_id;
        if (!res) break;
        res = this.start_x_coor == obj.start_x_coor;
        if (!res) break;
        res = this.start_y_coor == obj.start_y_coor;
        if (!res) break;
        res = this.end_x_coor == obj.end_x_coor;
        if (!res) break;
        res = this.end_y_coor == obj.end_y_coor;
        if (!res) break;
        res = this.up_node_id == obj.up_node_id;
        if (!res) break;
        res = this.dn_node_id == obj.dn_node_id;
        if (!res) break;
        res = this.up_node_desc == obj.up_node_desc ||
         (this.up_node_desc != null && obj.up_node_desc != null && this.up_node_desc.equals(obj.up_node_desc));
        if (!res) break;
        res = this.dn_node_desc == obj.dn_node_desc ||
         (this.dn_node_desc != null && obj.dn_node_desc != null && this.dn_node_desc.equals(obj.dn_node_desc));
        if (!res) break;
        res = this.dist_to_upnode == obj.dist_to_upnode;
        if (!res) break;
        res = this.loc_type == obj.loc_type;
        if (!res) break;
        res = this.loc_code == obj.loc_code;
        if (!res) break;
        res = this.loc_detail == obj.loc_detail ||
         (this.loc_detail != null && obj.loc_detail != null && this.loc_detail.equals(obj.loc_detail));
        if (!res) break;
        res = this.lane_blockage == obj.lane_blockage ||
         (this.lane_blockage != null && obj.lane_blockage != null && this.lane_blockage.equals(obj.lane_blockage));
        if (!res) break;
        res = this.source == obj.source;
        if (!res) break;
        res = this.congt_status == obj.congt_status;
        if (!res) break;
        res = this.congt_sdt_date == obj.congt_sdt_date;
        if (!res) break;
        res = this.congt_edt_date == obj.congt_edt_date;
        if (!res) break;
        res = this.q_end_point == obj.q_end_point;
        if (!res) break;
        res = this.q_end_x_coor == obj.q_end_x_coor;
        if (!res) break;
        res = this.q_end_y_coor == obj.q_end_y_coor;
        if (!res) break;
        res = this.time_of_removal == obj.time_of_removal;
        if (!res) break;
        res = this.type_detail == obj.type_detail;
        if (!res) break;
        res = this.fatal_no == obj.fatal_no;
        if (!res) break;
        res = this.serious_no == obj.serious_no;
        if (!res) break;
        res = this.slight_no == obj.slight_no;
        if (!res) break;
        res = this.comments == obj.comments ||
         (this.comments != null && obj.comments != null && this.comments.equals(obj.comments));
        if (!res) break;
        res = this.veri_state == obj.veri_state;
        if (!res) break;
        res = this.dispatch_vrs == obj.dispatch_vrs;
        if (!res) break;
        res = this.dispatch_ltm == obj.dispatch_ltm;
        if (!res) break;
        res = this.display_link_id == obj.display_link_id;
        if (!res) break;
        res = this.nb_of_veh == obj.nb_of_veh;
        if (!res) break;
        res = this.important == obj.important;
        if (!res) break;
        res = this.up_site_id == obj.up_site_id;
        if (!res) break;
        res = this.dn_site_id == obj.dn_site_id;
        if (!res) break;
        res = this.cause == obj.cause;
        if (!res) break;
        res = this.dist_to_link_upnode == obj.dist_to_link_upnode;
        if (!res) break;
        res = this.congEndLocation == obj.congEndLocation ||
         (this.congEndLocation != null && obj.congEndLocation != null && this.congEndLocation.equals(obj.congEndLocation));
        if (!res) break;
        res = this.other_source == obj.other_source ||
         (this.other_source != null && obj.other_source != null && this.other_source.equals(obj.other_source));
        if (!res) break;
        res = this.cam_id == obj.cam_id ||
         (this.cam_id != null && obj.cam_id != null && this.cam_id.equals(obj.cam_id));
        if (!res) break;
        res = this.max_q_length == obj.max_q_length;
        if (!res) break;
        res = this.tunnel_x == obj.tunnel_x;
        if (!res) break;
        res = this.tunnel_y == obj.tunnel_y;
        if (!res) break;
        res = this.fax_comments == obj.fax_comments ||
         (this.fax_comments != null && obj.fax_comments != null && this.fax_comments.equals(obj.fax_comments));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
