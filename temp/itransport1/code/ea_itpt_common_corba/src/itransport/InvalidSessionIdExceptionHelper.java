package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::InvalidSessionIdException
 * <li> <b>Repository Id</b> IDL:itransport/InvalidSessionIdException:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * exception InvalidSessionIdException {
  ...
};
 * </pre>
 */
public final class InvalidSessionIdExceptionHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.InvalidSessionIdException read (final org.omg.CORBA.portable.InputStream _input) {
    if (!_input.read_string().equals(id())) {
      throw new org.omg.CORBA.MARSHAL("Mismatched repository id");
    }
    final itransport.InvalidSessionIdException _result = new itransport.InvalidSessionIdException();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.InvalidSessionIdException _vis_value) {
    _output.write_string(id());
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.InvalidSessionIdException _vis_value) {
    any.insert_Streamable(new itransport.InvalidSessionIdExceptionHolder(_vis_value));
  }

  public static itransport.InvalidSessionIdException extract (final org.omg.CORBA.Any any) {
    itransport.InvalidSessionIdException _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.InvalidSessionIdExceptionHolder _vis_holder = new itransport.InvalidSessionIdExceptionHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.InvalidSessionIdExceptionHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[0];
          
          _type = _orb().create_exception_tc(id(), "InvalidSessionIdException", members);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/InvalidSessionIdException:1.0";
  }
}
