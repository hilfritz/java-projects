package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/itpt_workspace/OIM_main/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structNEA2HrNowCast
 * <li> <b>Repository Id</b> IDL:itransport/structNEA2HrNowCast:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structNEA2HrNowCast {
  ...
};
 * </pre>
 */
public final class structNEA2HrNowCastHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structNEA2HrNowCast read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.structNEA2HrNowCast _result = new itransport.structNEA2HrNowCast();
    _result.FORECAST_DATETIME = _input.read_longlong();
    _result.VALID_TIME = _input.read_string();
    _result.LOCATION_NAME = _input.read_string();
    _result.LOCATION_LAT = _input.read_float();
    _result.LOCATION_LON = _input.read_float();
    _result.FORECAST = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structNEA2HrNowCast _vis_value) {
    _output.write_longlong((long)_vis_value.FORECAST_DATETIME);
    _output.write_string((java.lang.String)_vis_value.VALID_TIME);
    _output.write_string((java.lang.String)_vis_value.LOCATION_NAME);
    _output.write_float((float)_vis_value.LOCATION_LAT);
    _output.write_float((float)_vis_value.LOCATION_LON);
    _output.write_string((java.lang.String)_vis_value.FORECAST);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structNEA2HrNowCast _vis_value) {
    any.insert_Streamable(new itransport.structNEA2HrNowCastHolder(_vis_value));
  }

  public static itransport.structNEA2HrNowCast extract (final org.omg.CORBA.Any any) {
    itransport.structNEA2HrNowCast _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.structNEA2HrNowCastHolder _vis_holder = new itransport.structNEA2HrNowCastHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.structNEA2HrNowCastHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[6];
          members[0] = new org.omg.CORBA.StructMember("FORECAST_DATETIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[1] = new org.omg.CORBA.StructMember("VALID_TIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("LOCATION_NAME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("LOCATION_LAT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[4] = new org.omg.CORBA.StructMember("LOCATION_LON", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[5] = new org.omg.CORBA.StructMember("FORECAST", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "structNEA2HrNowCast", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/structNEA2HrNowCast:1.0";
  }
}
