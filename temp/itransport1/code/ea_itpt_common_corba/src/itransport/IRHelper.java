package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR
 * <li> <b>Repository Id</b> IDL:itransport/IR:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR {
  ...
};
 * </pre>
 */
public final class IRHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IR read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.IR _result = new itransport.IR();
    _result.irmain = itransport.IR_MainHelper.read(_input);
    _result.irtype = _input.read_any();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IR _vis_value) {
    if (_vis_value.irmain == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.IR_MainHelper.write(_output, _vis_value.irmain);
    _output.write_any((org.omg.CORBA.Any)_vis_value.irtype);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IR _vis_value) {
    any.insert_Streamable(new itransport.IRHolder(_vis_value));
  }

  public static itransport.IR extract (final org.omg.CORBA.Any any) {
    itransport.IR _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IRHolder _vis_holder = new itransport.IRHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.IRHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("irmain", itransport.IR_MainHelper.type(), null);
          members[1] = new org.omg.CORBA.StructMember("irtype", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_any), null);
          _type = _orb().create_struct_tc(id(), "IR", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IR:1.0";
  }
}
