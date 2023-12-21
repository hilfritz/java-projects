package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::SMSRecv
 * <li> <b>Repository Id</b> IDL:UMH/SMSRecv:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMSRecv {
  ...
};
 * </pre>
 */
public final class SMSRecvHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static UMH.SMSRecv read (final org.omg.CORBA.portable.InputStream _input) {
    final UMH.SMSRecv _result = new UMH.SMSRecv();
    _result.RecvDateTime = _input.read_longlong();
    _result.Msg = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final UMH.SMSRecv _vis_value) {
    _output.write_longlong((long)_vis_value.RecvDateTime);
    _output.write_string((java.lang.String)_vis_value.Msg);
  }

  public static void insert (final org.omg.CORBA.Any any, final UMH.SMSRecv _vis_value) {
    any.insert_Streamable(new UMH.SMSRecvHolder(_vis_value));
  }

  public static UMH.SMSRecv extract (final org.omg.CORBA.Any any) {
    UMH.SMSRecv _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      UMH.SMSRecvHolder _vis_holder = new UMH.SMSRecvHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = UMH.SMSRecvHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("RecvDateTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[1] = new org.omg.CORBA.StructMember("Msg", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "SMSRecv", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/SMSRecv:1.0";
  }
}
