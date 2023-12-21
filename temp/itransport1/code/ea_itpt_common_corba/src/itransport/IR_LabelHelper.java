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
public final class IR_LabelHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IR_Label read (final org.omg.CORBA.portable.InputStream _input) {
    return itransport.IR_Label.from_int(_input.read_long());
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IR_Label _vis_value) {
    if (_vis_value == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    _output.write_long(_vis_value.value());
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IR_Label _vis_value) {
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      ((com.inprise.vbroker.CORBA.Any)any).insert_enum(_vis_value.value(), itransport.IR_LabelHelper.type());
    }
    else {
      org.omg.CORBA.portable.OutputStream output = any.create_output_stream();
      itransport.IR_LabelHelper.write(output, _vis_value);
      any.read_value(output.create_input_stream(), itransport.IR_LabelHelper.type());
    }

  }

  public static itransport.IR_Label extract (final org.omg.CORBA.Any any) {
    itransport.IR_Label _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      _vis_value = itransport.IR_Label.from_int(((com.inprise.vbroker.CORBA.Any)any).extract_enum(type()));
    }
    else {
      _vis_value = itransport.IR_LabelHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          final java.lang.String members[] = new java.lang.String[] {"ir_type",
                                                                     "ir_dir",
                                                                     "ir_loc_type",
                                                                     "ir_loc_code",
                                                                     "ir_ent",
                                                                     "ir_exit",
                                                                     "ir_veri_state",
                                                                     "ir_lane_blk",
                                                                     "ir_source",
                                                                     "ir_acc_type",
                                                                     "ir_road_state",
                                                                     "ir_towing_type",
                                                                     "ir_danger_type",
                                                                     "ir_partner_type",
                                                                     "ir_rdwk_type",
                                                                     "ir_tp_clearance",
                                                                     "ir_obstacle_type",
                                                                     "ir_traffic_state",
                                                                     "ir_brkdn_type",
                                                                     "ir_visibility",
                                                                     "ir_opinion",
                                                                     "ir_weather_event",
                                                                     "ir_weather_detail",
                                                                     "ir_tem_ap_status",
                                                                     "ir_veh_cate",
                                                                     "ir_plant_failure"};
          _type = _orb().create_enum_tc(id(), "IR_Label", members);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IR_Label:1.0";
  }
}
