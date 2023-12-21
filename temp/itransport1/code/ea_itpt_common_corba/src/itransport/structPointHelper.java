package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structPoint
 * <li> <b>Repository Id</b> IDL:itransport/structPoint:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structPoint {
  ...
};
 * </pre>
 */
public final class structPointHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structPoint read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.structPoint _result = new itransport.structPoint();
    _result.x_coor = _input.read_double();
    _result.y_corr = _input.read_double();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structPoint _vis_value) {
    _output.write_double((double)_vis_value.x_coor);
    _output.write_double((double)_vis_value.y_corr);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structPoint _vis_value) {
    any.insert_Streamable(new itransport.structPointHolder(_vis_value));
  }

  public static itransport.structPoint extract (final org.omg.CORBA.Any any) {
    itransport.structPoint _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.structPointHolder _vis_holder = new itransport.structPointHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.structPointHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("x_coor", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_double), null);
          members[1] = new org.omg.CORBA.StructMember("y_corr", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_double), null);
          _type = _orb().create_struct_tc(id(), "structPoint", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/structPoint:1.0";
  }
}
