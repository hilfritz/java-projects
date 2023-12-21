package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EATravelTimeData
 * <li> <b>Repository Id</b> IDL:itransport/ea/EATravelTimeData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EATravelTimeData {
  ...
};
 * </pre>
 */
public final class EATravelTimeDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ea.EATravelTimeData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.ea.EATravelTimeData _result = new itransport.ea.EATravelTimeData();
    _result.origin = _input.read_string();
    _result.originLinkId = _input.read_long();
    _result.destination = _input.read_string();
    _result.destLinkId = _input.read_long();
    _result.travelTime = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ea.EATravelTimeData _vis_value) {
    _output.write_string((java.lang.String)_vis_value.origin);
    _output.write_long((int)_vis_value.originLinkId);
    _output.write_string((java.lang.String)_vis_value.destination);
    _output.write_long((int)_vis_value.destLinkId);
    _output.write_long((int)_vis_value.travelTime);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ea.EATravelTimeData _vis_value) {
    any.insert_Streamable(new itransport.ea.EATravelTimeDataHolder(_vis_value));
  }

  public static itransport.ea.EATravelTimeData extract (final org.omg.CORBA.Any any) {
    itransport.ea.EATravelTimeData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ea.EATravelTimeDataHolder _vis_holder = new itransport.ea.EATravelTimeDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.ea.EATravelTimeDataHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[5];
          members[0] = new org.omg.CORBA.StructMember("origin", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("originLinkId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("destination", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("destLinkId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[4] = new org.omg.CORBA.StructMember("travelTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "EATravelTimeData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ea/EATravelTimeData:1.0";
  }
}
