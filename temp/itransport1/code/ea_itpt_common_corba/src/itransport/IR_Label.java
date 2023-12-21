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
public final class IR_Label implements org.omg.CORBA.portable.IDLEntity {
  private /* [JDK 1.1.x BUG] final */ int __value;

  
  public static final int _ir_type = 0;
  
  public static final int _ir_dir = 1;
  
  public static final int _ir_loc_type = 2;
  
  public static final int _ir_loc_code = 3;
  
  public static final int _ir_ent = 4;
  
  public static final int _ir_exit = 5;
  
  public static final int _ir_veri_state = 6;
  
  public static final int _ir_lane_blk = 7;
  
  public static final int _ir_source = 8;
  
  public static final int _ir_acc_type = 9;
  
  public static final int _ir_road_state = 10;
  
  public static final int _ir_towing_type = 11;
  
  public static final int _ir_danger_type = 12;
  
  public static final int _ir_partner_type = 13;
  
  public static final int _ir_rdwk_type = 14;
  
  public static final int _ir_tp_clearance = 15;
  
  public static final int _ir_obstacle_type = 16;
  
  public static final int _ir_traffic_state = 17;
  
  public static final int _ir_brkdn_type = 18;
  
  public static final int _ir_visibility = 19;
  
  public static final int _ir_opinion = 20;
  
  public static final int _ir_weather_event = 21;
  
  public static final int _ir_weather_detail = 22;
  
  public static final int _ir_tem_ap_status = 23;
  
  public static final int _ir_veh_cate = 24;
  
  public static final int _ir_plant_failure = 25;

  
  public static final IR_Label ir_type = new IR_Label(_ir_type);
  
  public static final IR_Label ir_dir = new IR_Label(_ir_dir);
  
  public static final IR_Label ir_loc_type = new IR_Label(_ir_loc_type);
  
  public static final IR_Label ir_loc_code = new IR_Label(_ir_loc_code);
  
  public static final IR_Label ir_ent = new IR_Label(_ir_ent);
  
  public static final IR_Label ir_exit = new IR_Label(_ir_exit);
  
  public static final IR_Label ir_veri_state = new IR_Label(_ir_veri_state);
  
  public static final IR_Label ir_lane_blk = new IR_Label(_ir_lane_blk);
  
  public static final IR_Label ir_source = new IR_Label(_ir_source);
  
  public static final IR_Label ir_acc_type = new IR_Label(_ir_acc_type);
  
  public static final IR_Label ir_road_state = new IR_Label(_ir_road_state);
  
  public static final IR_Label ir_towing_type = new IR_Label(_ir_towing_type);
  
  public static final IR_Label ir_danger_type = new IR_Label(_ir_danger_type);
  
  public static final IR_Label ir_partner_type = new IR_Label(_ir_partner_type);
  
  public static final IR_Label ir_rdwk_type = new IR_Label(_ir_rdwk_type);
  
  public static final IR_Label ir_tp_clearance = new IR_Label(_ir_tp_clearance);
  
  public static final IR_Label ir_obstacle_type = new IR_Label(_ir_obstacle_type);
  
  public static final IR_Label ir_traffic_state = new IR_Label(_ir_traffic_state);
  
  public static final IR_Label ir_brkdn_type = new IR_Label(_ir_brkdn_type);
  
  public static final IR_Label ir_visibility = new IR_Label(_ir_visibility);
  
  public static final IR_Label ir_opinion = new IR_Label(_ir_opinion);
  
  public static final IR_Label ir_weather_event = new IR_Label(_ir_weather_event);
  
  public static final IR_Label ir_weather_detail = new IR_Label(_ir_weather_detail);
  
  public static final IR_Label ir_tem_ap_status = new IR_Label(_ir_tem_ap_status);
  
  public static final IR_Label ir_veh_cate = new IR_Label(_ir_veh_cate);
  
  public static final IR_Label ir_plant_failure = new IR_Label(_ir_plant_failure);

  protected IR_Label (final int _vis_value) {
    this.__value = _vis_value;
  }

  public int value () {
    return __value;
  }

  public static IR_Label from_int (final int _vis_value) {
    switch (_vis_value) {
      case 0: return ir_type;
      case 1: return ir_dir;
      case 2: return ir_loc_type;
      case 3: return ir_loc_code;
      case 4: return ir_ent;
      case 5: return ir_exit;
      case 6: return ir_veri_state;
      case 7: return ir_lane_blk;
      case 8: return ir_source;
      case 9: return ir_acc_type;
      case 10: return ir_road_state;
      case 11: return ir_towing_type;
      case 12: return ir_danger_type;
      case 13: return ir_partner_type;
      case 14: return ir_rdwk_type;
      case 15: return ir_tp_clearance;
      case 16: return ir_obstacle_type;
      case 17: return ir_traffic_state;
      case 18: return ir_brkdn_type;
      case 19: return ir_visibility;
      case 20: return ir_opinion;
      case 21: return ir_weather_event;
      case 22: return ir_weather_detail;
      case 23: return ir_tem_ap_status;
      case 24: return ir_veh_cate;
      case 25: return ir_plant_failure;
      default: throw new org.omg.CORBA.BAD_PARAM();
    }
  }
  public java.lang.String toString() {
    switch (__value) {
      case 0: return "ir_type";
      case 1: return "ir_dir";
      case 2: return "ir_loc_type";
      case 3: return "ir_loc_code";
      case 4: return "ir_ent";
      case 5: return "ir_exit";
      case 6: return "ir_veri_state";
      case 7: return "ir_lane_blk";
      case 8: return "ir_source";
      case 9: return "ir_acc_type";
      case 10: return "ir_road_state";
      case 11: return "ir_towing_type";
      case 12: return "ir_danger_type";
      case 13: return "ir_partner_type";
      case 14: return "ir_rdwk_type";
      case 15: return "ir_tp_clearance";
      case 16: return "ir_obstacle_type";
      case 17: return "ir_traffic_state";
      case 18: return "ir_brkdn_type";
      case 19: return "ir_visibility";
      case 20: return "ir_opinion";
      case 21: return "ir_weather_event";
      case 22: return "ir_weather_detail";
      case 23: return "ir_tem_ap_status";
      case 24: return "ir_veh_cate";
      case 25: return "ir_plant_failure";
      default: throw new org.omg.CORBA.BAD_PARAM();
    }
  }

  public boolean equals (java.lang.Object o) {
    if (this == o)
      return true;
    if (o == null)
      return false;
    return o instanceof itransport.IR_Label
      ? this.__value == ((itransport.IR_Label)o).__value
      : false;
  }
}
