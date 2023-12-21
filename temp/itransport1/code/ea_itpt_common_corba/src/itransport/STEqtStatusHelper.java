package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::STEqtStatus
 * <li> <b>Repository Id</b> IDL:itransport/STEqtStatus:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct STEqtStatus {
  ...
};
 * </pre>
 */
public final class STEqtStatusHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.STEqtStatus read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.STEqtStatus _result = new itransport.STEqtStatus();
    _result.eqt_id = _input.read_string();
    _result.detectTime = _input.read_longlong();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.STEqtStatus _vis_value) {
    _output.write_string((java.lang.String)_vis_value.eqt_id);
    _output.write_longlong((long)_vis_value.detectTime);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.STEqtStatus _vis_value) {
    any.insert_Streamable(new itransport.STEqtStatusHolder(_vis_value));
  }

  public static itransport.STEqtStatus extract (final org.omg.CORBA.Any any) {
    itransport.STEqtStatus _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.STEqtStatusHolder _vis_holder = new itransport.STEqtStatusHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.STEqtStatusHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("eqt_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("detectTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          _type = _orb().create_struct_tc(id(), "STEqtStatus", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/STEqtStatus:1.0";
  }
}
