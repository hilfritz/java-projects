package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EmasSystemProblemStruct
 * <li> <b>Repository Id</b> IDL:itransport/EmasSystemProblemStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EmasSystemProblemStruct {
  ...
};
 * </pre>
 */
public final class EmasSystemProblemStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.EmasSystemProblemStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.EmasSystemProblemStruct _result = new itransport.EmasSystemProblemStruct();
    _result.equipment_id = _input.read_string();
    _result.STATUS = _input.read_short();
    _result.error_msg = _input.read_string();
    _result.bad_sys_cnt = _input.read_short();
    _result.NODE_CONN = _input.read_short();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.EmasSystemProblemStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.equipment_id);
    _output.write_short((short)_vis_value.STATUS);
    _output.write_string((java.lang.String)_vis_value.error_msg);
    _output.write_short((short)_vis_value.bad_sys_cnt);
    _output.write_short((short)_vis_value.NODE_CONN);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.EmasSystemProblemStruct _vis_value) {
    any.insert_Streamable(new itransport.EmasSystemProblemStructHolder(_vis_value));
  }

  public static itransport.EmasSystemProblemStruct extract (final org.omg.CORBA.Any any) {
    itransport.EmasSystemProblemStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.EmasSystemProblemStructHolder _vis_holder = new itransport.EmasSystemProblemStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.EmasSystemProblemStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[5];
          members[0] = new org.omg.CORBA.StructMember("equipment_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("STATUS", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[2] = new org.omg.CORBA.StructMember("error_msg", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("bad_sys_cnt", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[4] = new org.omg.CORBA.StructMember("NODE_CONN", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          _type = _orb().create_struct_tc(id(), "EmasSystemProblemStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/EmasSystemProblemStruct:1.0";
  }
}
