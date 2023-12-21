package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::System_Status
 * <li> <b>Repository Id</b> IDL:itransport/System_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct System_Status {
  ...
};
 * </pre>
 */
public final class System_StatusHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.System_Status read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.System_Status _result = new itransport.System_Status();
    _result.status = itransport.Interface_Status_SeqHelper.read(_input);
    _result.bad_sys_cnt = _input.read_short();
    _result.fire_progress = itransport.FireProcessStructHelper.read(_input);
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.System_Status _vis_value) {
    itransport.Interface_Status_SeqHelper.write(_output, _vis_value.status);
    _output.write_short((short)_vis_value.bad_sys_cnt);
    if (_vis_value.fire_progress == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.FireProcessStructHelper.write(_output, _vis_value.fire_progress);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.System_Status _vis_value) {
    any.insert_Streamable(new itransport.System_StatusHolder(_vis_value));
  }

  public static itransport.System_Status extract (final org.omg.CORBA.Any any) {
    itransport.System_Status _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.System_StatusHolder _vis_holder = new itransport.System_StatusHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.System_StatusHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[3];
          members[0] = new org.omg.CORBA.StructMember("status", itransport.Interface_Status_SeqHelper.type(), null);
          members[1] = new org.omg.CORBA.StructMember("bad_sys_cnt", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[2] = new org.omg.CORBA.StructMember("fire_progress", itransport.FireProcessStructHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "System_Status", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/System_Status:1.0";
  }
}
