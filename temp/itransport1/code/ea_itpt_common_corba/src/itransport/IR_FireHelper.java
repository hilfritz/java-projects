package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Fire
 * <li> <b>Repository Id</b> IDL:itransport/IR_Fire:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Fire {
  ...
};
 * </pre>
 */
public final class IR_FireHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IR_Fire read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.IR_Fire _result = new itransport.IR_Fire();
    _result.nouse = _input.read_octet();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IR_Fire _vis_value) {
    _output.write_octet((byte)_vis_value.nouse);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IR_Fire _vis_value) {
    any.insert_Streamable(new itransport.IR_FireHolder(_vis_value));
  }

  public static itransport.IR_Fire extract (final org.omg.CORBA.Any any) {
    itransport.IR_Fire _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IR_FireHolder _vis_holder = new itransport.IR_FireHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.IR_FireHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[1];
          members[0] = new org.omg.CORBA.StructMember("nouse", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          _type = _orb().create_struct_tc(id(), "IR_Fire", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IR_Fire:1.0";
  }
}
