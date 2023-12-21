package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TravelTimeData
 * <li> <b>Repository Id</b> IDL:itransport/TravelTimeData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TravelTimeData {
  ...
};
 * </pre>
 */
public final class TravelTimeDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.TravelTimeData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.TravelTimeData _result = new itransport.TravelTimeData();
    _result.ODID = _input.read_long();
    _result.travelTime = _input.read_octet();
    _result.confidenceLevel = _input.read_octet();
    _result.measureType = _input.read_short();
    _result.timeStamp = _input.read_longlong();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.TravelTimeData _vis_value) {
    _output.write_long((int)_vis_value.ODID);
    _output.write_octet((byte)_vis_value.travelTime);
    _output.write_octet((byte)_vis_value.confidenceLevel);
    _output.write_short((short)_vis_value.measureType);
    _output.write_longlong((long)_vis_value.timeStamp);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.TravelTimeData _vis_value) {
    any.insert_Streamable(new itransport.TravelTimeDataHolder(_vis_value));
  }

  public static itransport.TravelTimeData extract (final org.omg.CORBA.Any any) {
    itransport.TravelTimeData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.TravelTimeDataHolder _vis_holder = new itransport.TravelTimeDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.TravelTimeDataHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("ODID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("travelTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[2] = new org.omg.CORBA.StructMember("confidenceLevel", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[3] = new org.omg.CORBA.StructMember("measureType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[4] = new org.omg.CORBA.StructMember("timeStamp", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          _type = _orb().create_struct_tc(id(), "TravelTimeData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/TravelTimeData:1.0";
  }
}
