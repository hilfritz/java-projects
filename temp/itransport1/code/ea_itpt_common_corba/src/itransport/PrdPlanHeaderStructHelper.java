package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PrdPlanHeaderStruct
 * <li> <b>Repository Id</b> IDL:itransport/PrdPlanHeaderStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PrdPlanHeaderStruct {
  ...
};
 * </pre>
 */
public final class PrdPlanHeaderStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.PrdPlanHeaderStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.PrdPlanHeaderStruct _result = new itransport.PrdPlanHeaderStruct();
    _result.PP_ID = _input.read_long();
    _result.PP = _input.read_string();
    _result.PP_TYPE = _input.read_short();
    _result.EXTERNAL_ID = _input.read_long();
    _result.INHIBITION = _input.read_short();
    _result.FIRE_MODE = _input.read_short();
    _result.DEACTIVATION = _input.read_short();
    _result.ZONE_ID = _input.read_short();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.PrdPlanHeaderStruct _vis_value) {
    _output.write_long((int)_vis_value.PP_ID);
    _output.write_string((java.lang.String)_vis_value.PP);
    _output.write_short((short)_vis_value.PP_TYPE);
    _output.write_long((int)_vis_value.EXTERNAL_ID);
    _output.write_short((short)_vis_value.INHIBITION);
    _output.write_short((short)_vis_value.FIRE_MODE);
    _output.write_short((short)_vis_value.DEACTIVATION);
    _output.write_short((short)_vis_value.ZONE_ID);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.PrdPlanHeaderStruct _vis_value) {
    any.insert_Streamable(new itransport.PrdPlanHeaderStructHolder(_vis_value));
  }

  public static itransport.PrdPlanHeaderStruct extract (final org.omg.CORBA.Any any) {
    itransport.PrdPlanHeaderStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.PrdPlanHeaderStructHolder _vis_holder = new itransport.PrdPlanHeaderStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.PrdPlanHeaderStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[8];
          members[0] = new org.omg.CORBA.StructMember("PP_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("PP", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("PP_TYPE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[3] = new org.omg.CORBA.StructMember("EXTERNAL_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[4] = new org.omg.CORBA.StructMember("INHIBITION", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[5] = new org.omg.CORBA.StructMember("FIRE_MODE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[6] = new org.omg.CORBA.StructMember("DEACTIVATION", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[7] = new org.omg.CORBA.StructMember("ZONE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          _type = _orb().create_struct_tc(id(), "PrdPlanHeaderStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/PrdPlanHeaderStruct:1.0";
  }
}
