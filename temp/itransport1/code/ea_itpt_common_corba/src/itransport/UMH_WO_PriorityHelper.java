package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_WO_Priority
 * <li> <b>Repository Id</b> IDL:itransport/UMH_WO_Priority:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_WO_Priority {
  ...
};
 * </pre>
 */
public final class UMH_WO_PriorityHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.UMH_WO_Priority read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.UMH_WO_Priority _result = new itransport.UMH_WO_Priority();
    _result.priority_code = _input.read_long();
    _result.desc = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.UMH_WO_Priority _vis_value) {
    _output.write_long((int)_vis_value.priority_code);
    _output.write_string((java.lang.String)_vis_value.desc);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.UMH_WO_Priority _vis_value) {
    any.insert_Streamable(new itransport.UMH_WO_PriorityHolder(_vis_value));
  }

  public static itransport.UMH_WO_Priority extract (final org.omg.CORBA.Any any) {
    itransport.UMH_WO_Priority _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.UMH_WO_PriorityHolder _vis_holder = new itransport.UMH_WO_PriorityHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.UMH_WO_PriorityHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[2];
          members[0] = new org.omg.CORBA.StructMember("priority_code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("desc", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "UMH_WO_Priority", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/UMH_WO_Priority:1.0";
  }
}
