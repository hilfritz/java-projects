package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TrafficAlertData
 * <li> <b>Repository Id</b> IDL:itransport/TrafficAlertData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TrafficAlertData {
  ...
};
 * </pre>
 */
public final class TrafficAlertDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.TrafficAlertData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.TrafficAlertData _result = new itransport.TrafficAlertData();
    _result.alertID = _input.read_string();
    _result.detTime = _input.read_longlong();
    _result.equipID = _input.read_string();
    _result.laneAffected = _input.read_short();
    _result.incidentType = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.TrafficAlertData _vis_value) {
    _output.write_string((java.lang.String)_vis_value.alertID);
    _output.write_longlong((long)_vis_value.detTime);
    _output.write_string((java.lang.String)_vis_value.equipID);
    _output.write_short((short)_vis_value.laneAffected);
    _output.write_string((java.lang.String)_vis_value.incidentType);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.TrafficAlertData _vis_value) {
    any.insert_Streamable(new itransport.TrafficAlertDataHolder(_vis_value));
  }

  public static itransport.TrafficAlertData extract (final org.omg.CORBA.Any any) {
    itransport.TrafficAlertData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.TrafficAlertDataHolder _vis_holder = new itransport.TrafficAlertDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.TrafficAlertDataHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("alertID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("detTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[2] = new org.omg.CORBA.StructMember("equipID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("laneAffected", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[4] = new org.omg.CORBA.StructMember("incidentType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "TrafficAlertData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/TrafficAlertData:1.0";
  }
}
