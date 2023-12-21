package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::OIEventObject
 * <li> <b>Repository Id</b> IDL:itransport/OIEventObject:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct OIEventObject {
  ...
};
 * </pre>
 */
public final class OIEventObjectHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.OIEventObject read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.OIEventObject _result = new itransport.OIEventObject();
    _result.EventNo = _input.read_long();
    _result.Detail = _input.read_any();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.OIEventObject _vis_value) {
    _output.write_long((int)_vis_value.EventNo);
    _output.write_any((org.omg.CORBA.Any)_vis_value.Detail);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.OIEventObject _vis_value) {
    any.insert_Streamable(new itransport.OIEventObjectHolder(_vis_value));
  }

  public static itransport.OIEventObject extract (final org.omg.CORBA.Any any) {
    itransport.OIEventObject _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.OIEventObjectHolder _vis_holder = new itransport.OIEventObjectHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.OIEventObjectHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("EventNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("Detail", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_any), null);
          _type = _orb().create_struct_tc(id(), "OIEventObject", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/OIEventObject:1.0";
  }
}
