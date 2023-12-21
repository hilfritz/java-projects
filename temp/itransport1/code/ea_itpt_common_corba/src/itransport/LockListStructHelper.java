package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LockListStruct
 * <li> <b>Repository Id</b> IDL:itransport/LockListStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LockListStruct {
  ...
};
 * </pre>
 */
public final class LockListStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.LockListStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.LockListStruct _result = new itransport.LockListStruct();
    _result.SITE_ID = _input.read_long();
    _result.CYCLE_TIME_LOCKED = _input.read_short();
    _result.CYCLE_TIME_LOCK_TIME = _input.read_longlong();
    _result.SPLIT_PLAN_LOCKED = _input.read_short();
    _result.SPLIT_PLAN_LOCK_TIME = _input.read_longlong();
    _result.OFFSET_PLAN_LOCKED = _input.read_short();
    _result.OFFSET_PLAN_LOCK_TIME = _input.read_longlong();
    _result.LINK_PLAN_LOCKED = _input.read_short();
    _result.LINK_PLAN_LOCK_TIME = _input.read_longlong();
    _result.ACTIVE_PHASE_SPLIT_LOCKED = _input.read_short();
    _result.ACTIVE_PHASE_SPLIT_LOCK_TIME = _input.read_longlong();
    _result.MD_LOCKED = _input.read_short();
    _result.MD_LOCK_TIME = _input.read_longlong();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.LockListStruct _vis_value) {
    _output.write_long((int)_vis_value.SITE_ID);
    _output.write_short((short)_vis_value.CYCLE_TIME_LOCKED);
    _output.write_longlong((long)_vis_value.CYCLE_TIME_LOCK_TIME);
    _output.write_short((short)_vis_value.SPLIT_PLAN_LOCKED);
    _output.write_longlong((long)_vis_value.SPLIT_PLAN_LOCK_TIME);
    _output.write_short((short)_vis_value.OFFSET_PLAN_LOCKED);
    _output.write_longlong((long)_vis_value.OFFSET_PLAN_LOCK_TIME);
    _output.write_short((short)_vis_value.LINK_PLAN_LOCKED);
    _output.write_longlong((long)_vis_value.LINK_PLAN_LOCK_TIME);
    _output.write_short((short)_vis_value.ACTIVE_PHASE_SPLIT_LOCKED);
    _output.write_longlong((long)_vis_value.ACTIVE_PHASE_SPLIT_LOCK_TIME);
    _output.write_short((short)_vis_value.MD_LOCKED);
    _output.write_longlong((long)_vis_value.MD_LOCK_TIME);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.LockListStruct _vis_value) {
    any.insert_Streamable(new itransport.LockListStructHolder(_vis_value));
  }

  public static itransport.LockListStruct extract (final org.omg.CORBA.Any any) {
    itransport.LockListStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.LockListStructHolder _vis_holder = new itransport.LockListStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.LockListStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[13];
          members[0] = new org.omg.CORBA.StructMember("SITE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("CYCLE_TIME_LOCKED", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[2] = new org.omg.CORBA.StructMember("CYCLE_TIME_LOCK_TIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[3] = new org.omg.CORBA.StructMember("SPLIT_PLAN_LOCKED", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[4] = new org.omg.CORBA.StructMember("SPLIT_PLAN_LOCK_TIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[5] = new org.omg.CORBA.StructMember("OFFSET_PLAN_LOCKED", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[6] = new org.omg.CORBA.StructMember("OFFSET_PLAN_LOCK_TIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[7] = new org.omg.CORBA.StructMember("LINK_PLAN_LOCKED", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[8] = new org.omg.CORBA.StructMember("LINK_PLAN_LOCK_TIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[9] = new org.omg.CORBA.StructMember("ACTIVE_PHASE_SPLIT_LOCKED", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[10] = new org.omg.CORBA.StructMember("ACTIVE_PHASE_SPLIT_LOCK_TIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[11] = new org.omg.CORBA.StructMember("MD_LOCKED", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[12] = new org.omg.CORBA.StructMember("MD_LOCK_TIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          _type = _orb().create_struct_tc(id(), "LockListStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/LockListStruct:1.0";
  }
}
