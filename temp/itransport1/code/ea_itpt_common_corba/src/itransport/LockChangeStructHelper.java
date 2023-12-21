package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LockChangeStruct
 * <li> <b>Repository Id</b> IDL:itransport/LockChangeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LockChangeStruct {
  ...
};
 * </pre>
 */
public final class LockChangeStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.LockChangeStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.LockChangeStruct _result = new itransport.LockChangeStruct();
    _result.SITE_ID = _input.read_long();
    _result.USER_ID = _input.read_string();
    _result.IW_ID = _input.read_string();
    _result.CYCLE_TIME_LOCKED = _input.read_short();
    _result.SPLIT_PLAN_LOCKED = _input.read_short();
    _result.OFFSET_PLAN_LOCKED = _input.read_short();
    _result.LINK_PLAN_LOCKED = _input.read_short();
    _result.ACTIVE_PHASE_SPLIT_LOCKED = _input.read_short();
    _result.MD_LOCKED = _input.read_short();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.LockChangeStruct _vis_value) {
    _output.write_long((int)_vis_value.SITE_ID);
    _output.write_string((java.lang.String)_vis_value.USER_ID);
    _output.write_string((java.lang.String)_vis_value.IW_ID);
    _output.write_short((short)_vis_value.CYCLE_TIME_LOCKED);
    _output.write_short((short)_vis_value.SPLIT_PLAN_LOCKED);
    _output.write_short((short)_vis_value.OFFSET_PLAN_LOCKED);
    _output.write_short((short)_vis_value.LINK_PLAN_LOCKED);
    _output.write_short((short)_vis_value.ACTIVE_PHASE_SPLIT_LOCKED);
    _output.write_short((short)_vis_value.MD_LOCKED);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.LockChangeStruct _vis_value) {
    any.insert_Streamable(new itransport.LockChangeStructHolder(_vis_value));
  }

  public static itransport.LockChangeStruct extract (final org.omg.CORBA.Any any) {
    itransport.LockChangeStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.LockChangeStructHolder _vis_holder = new itransport.LockChangeStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.LockChangeStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[9];
          members[0] = new org.omg.CORBA.StructMember("SITE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("USER_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("IW_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("CYCLE_TIME_LOCKED", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[4] = new org.omg.CORBA.StructMember("SPLIT_PLAN_LOCKED", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[5] = new org.omg.CORBA.StructMember("OFFSET_PLAN_LOCKED", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[6] = new org.omg.CORBA.StructMember("LINK_PLAN_LOCKED", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[7] = new org.omg.CORBA.StructMember("ACTIVE_PHASE_SPLIT_LOCKED", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[8] = new org.omg.CORBA.StructMember("MD_LOCKED", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          _type = _orb().create_struct_tc(id(), "LockChangeStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/LockChangeStruct:1.0";
  }
}
