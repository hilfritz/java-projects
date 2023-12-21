package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LOSData
 * <li> <b>Repository Id</b> IDL:itransport/LOSData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LOSData {
  ...
};
 * </pre>
 */
public final class LOSDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.LOSData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.LOSData _result = new itransport.LOSData();
    _result.equipID = _input.read_string();
    _result.detTime = _input.read_longlong();
    _result.laneID = _input.read_octet();
    _result.laneType = _input.read_octet();
    _result.levelCode = _input.read_octet();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.LOSData _vis_value) {
    _output.write_string((java.lang.String)_vis_value.equipID);
    _output.write_longlong((long)_vis_value.detTime);
    _output.write_octet((byte)_vis_value.laneID);
    _output.write_octet((byte)_vis_value.laneType);
    _output.write_octet((byte)_vis_value.levelCode);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.LOSData _vis_value) {
    any.insert_Streamable(new itransport.LOSDataHolder(_vis_value));
  }

  public static itransport.LOSData extract (final org.omg.CORBA.Any any) {
    itransport.LOSData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.LOSDataHolder _vis_holder = new itransport.LOSDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.LOSDataHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("equipID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("detTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[2] = new org.omg.CORBA.StructMember("laneID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[3] = new org.omg.CORBA.StructMember("laneType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[4] = new org.omg.CORBA.StructMember("levelCode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          _type = _orb().create_struct_tc(id(), "LOSData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/LOSData:1.0";
  }
}
