package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FireAreaPlanMapping
 * <li> <b>Repository Id</b> IDL:itransport/FireAreaPlanMapping:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FireAreaPlanMapping {
  ...
};
 * </pre>
 */
public final class FireAreaPlanMappingHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.FireAreaPlanMapping read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.FireAreaPlanMapping _result = new itransport.FireAreaPlanMapping();
    _result.FIREAREA_ID = _input.read_short();
    _result.FIRE_PLANT_PLAN = _input.read_string();
    _result.TRAFFIC_FIRE_PLAN = _input.read_string();
    _result.DEACT_VD_PLAN = _input.read_string();
    _result.DEACT_PD_PLAN = _input.read_string();
    _result.DEACT_EME_PLAN = _input.read_string();
    _result.DEACT_VENT_PLAN = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.FireAreaPlanMapping _vis_value) {
    _output.write_short((short)_vis_value.FIREAREA_ID);
    _output.write_string((java.lang.String)_vis_value.FIRE_PLANT_PLAN);
    _output.write_string((java.lang.String)_vis_value.TRAFFIC_FIRE_PLAN);
    _output.write_string((java.lang.String)_vis_value.DEACT_VD_PLAN);
    _output.write_string((java.lang.String)_vis_value.DEACT_PD_PLAN);
    _output.write_string((java.lang.String)_vis_value.DEACT_EME_PLAN);
    _output.write_string((java.lang.String)_vis_value.DEACT_VENT_PLAN);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.FireAreaPlanMapping _vis_value) {
    any.insert_Streamable(new itransport.FireAreaPlanMappingHolder(_vis_value));
  }

  public static itransport.FireAreaPlanMapping extract (final org.omg.CORBA.Any any) {
    itransport.FireAreaPlanMapping _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.FireAreaPlanMappingHolder _vis_holder = new itransport.FireAreaPlanMappingHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.FireAreaPlanMappingHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          if (_initializing) {
            return _orb().create_recursive_tc(id());
          }
          _initializing = true;
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[7];
          members[0] = new org.omg.CORBA.StructMember("FIREAREA_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[1] = new org.omg.CORBA.StructMember("FIRE_PLANT_PLAN", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("TRAFFIC_FIRE_PLAN", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("DEACT_VD_PLAN", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("DEACT_PD_PLAN", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("DEACT_EME_PLAN", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("DEACT_VENT_PLAN", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "FireAreaPlanMapping", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/FireAreaPlanMapping:1.0";
  }
}
