package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Label
 * <li> <b>Repository Id</b> IDL:itransport/IR_Label:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * enum IR_Label {ir_type, ir_dir, ir_loc_type, ir_loc_code, ir_ent, ir_exit,
               ir_veri_state, ir_lane_blk, ir_source, ir_acc_type,
               ir_road_state, ir_towing_type, ir_danger_type, ir_partner_type,
               ir_rdwk_type, ir_tp_clearance, ir_obstacle_type,
               ir_traffic_state, ir_brkdn_type, ir_visibility, ir_opinion,
               ir_weather_event, ir_weather_detail, ir_tem_ap_status,
               ir_veh_cate, ir_plant_failure};
 * </pre>
 */
public final class IR_LabelHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR_Label value;

public IR_LabelHolder () {
}

public IR_LabelHolder (final itransport.IR_Label _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IR_LabelHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IR_LabelHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IR_LabelHelper.type();
}
}
