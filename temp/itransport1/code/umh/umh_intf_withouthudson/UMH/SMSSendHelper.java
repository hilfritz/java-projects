package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::SMSSend
 * <li> <b>Repository Id</b> IDL:UMH/SMSSend:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMSSend {
  ...
};
 * </pre>
 */
public final class SMSSendHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static UMH.SMSSend read (final org.omg.CORBA.portable.InputStream _input) {
    final UMH.SMSSend _result = new UMH.SMSSend();
    _result.Msg = _input.read_string();
    _result.PhoneNos = UMH.Seq_StringHelper.read(_input);
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final UMH.SMSSend _vis_value) {
    _output.write_string((java.lang.String)_vis_value.Msg);
    UMH.Seq_StringHelper.write(_output, _vis_value.PhoneNos);
  }

  public static void insert (final org.omg.CORBA.Any any, final UMH.SMSSend _vis_value) {
    any.insert_Streamable(new UMH.SMSSendHolder(_vis_value));
  }

  public static UMH.SMSSend extract (final org.omg.CORBA.Any any) {
    UMH.SMSSend _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      UMH.SMSSendHolder _vis_holder = new UMH.SMSSendHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = UMH.SMSSendHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("Msg", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("PhoneNos", UMH.Seq_StringHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "SMSSend", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:UMH/SMSSend:1.0";
  }
}
