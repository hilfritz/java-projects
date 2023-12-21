package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::ShutdownSignal
 * <li> <b>Repository Id</b> IDL:UMH/ShutdownSignal:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ShutdownSignal {
  ...
};
 * </pre>
 */
public final class ShutdownSignalHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static UMH.ShutdownSignal read (final org.omg.CORBA.portable.InputStream _input) {
    final UMH.ShutdownSignal _result = new UMH.ShutdownSignal();
    _result.ShutdownDateTime = _input.read_longlong();
    _result.Status = _input.read_short();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final UMH.ShutdownSignal _vis_value) {
    _output.write_longlong((long)_vis_value.ShutdownDateTime);
    _output.write_short((short)_vis_value.Status);
  }

  public static void insert (final org.omg.CORBA.Any any, final UMH.ShutdownSignal _vis_value) {
    any.insert_Streamable(new UMH.ShutdownSignalHolder(_vis_value));
  }

  public static UMH.ShutdownSignal extract (final org.omg.CORBA.Any any) {
    UMH.ShutdownSignal _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      UMH.ShutdownSignalHolder _vis_holder = new UMH.ShutdownSignalHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = UMH.ShutdownSignalHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("ShutdownDateTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[1] = new org.omg.CORBA.StructMember("Status", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          _type = _orb().create_struct_tc(id(), "ShutdownSignal", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/ShutdownSignal:1.0";
  }
}
