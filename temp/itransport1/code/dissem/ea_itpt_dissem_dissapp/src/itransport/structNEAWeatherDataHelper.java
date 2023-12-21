package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147/itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structNEAWeatherData
 * <li> <b>Repository Id</b> IDL:itransport/structNEAWeatherData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structNEAWeatherData {
  ...
};
 * </pre>
 */
public final class structNEAWeatherDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structNEAWeatherData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.structNEAWeatherData _result = new itransport.structNEAWeatherData();
    _result.record_datetime = _input.read_longlong();
    _result.id = _input.read_string();
    _result.name = _input.read_string();
    _result.status = _input.read_string();
    _result.latitude = _input.read_float();
    _result.longitude = _input.read_float();
    _result.dbt_1m_f = _input.read_float();
    _result.dbt_1m_f_unit = _input.read_string();
    _result.tb1_rainfall_5min_total_f = _input.read_float();
    _result.tb1_rainfall_5min_total_f_unit = _input.read_string();
    _result.tb1_rainfall_30min_total_f = _input.read_float();
    _result.tb1_rainfall_30min_total_f_unit = _input.read_string();
    _result.tb1_rainfall_1hr_total_f = _input.read_float();
    _result.tb1_rainfall_1hr_total_f_unit = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structNEAWeatherData _vis_value) {
    _output.write_longlong((long)_vis_value.record_datetime);
    _output.write_string((java.lang.String)_vis_value.id);
    _output.write_string((java.lang.String)_vis_value.name);
    _output.write_string((java.lang.String)_vis_value.status);
    _output.write_float((float)_vis_value.latitude);
    _output.write_float((float)_vis_value.longitude);
    _output.write_float((float)_vis_value.dbt_1m_f);
    _output.write_string((java.lang.String)_vis_value.dbt_1m_f_unit);
    _output.write_float((float)_vis_value.tb1_rainfall_5min_total_f);
    _output.write_string((java.lang.String)_vis_value.tb1_rainfall_5min_total_f_unit);
    _output.write_float((float)_vis_value.tb1_rainfall_30min_total_f);
    _output.write_string((java.lang.String)_vis_value.tb1_rainfall_30min_total_f_unit);
    _output.write_float((float)_vis_value.tb1_rainfall_1hr_total_f);
    _output.write_string((java.lang.String)_vis_value.tb1_rainfall_1hr_total_f_unit);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structNEAWeatherData _vis_value) {
    any.insert_Streamable(new itransport.structNEAWeatherDataHolder(_vis_value));
  }

  public static itransport.structNEAWeatherData extract (final org.omg.CORBA.Any any) {
    itransport.structNEAWeatherData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.structNEAWeatherDataHolder _vis_holder = new itransport.structNEAWeatherDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.structNEAWeatherDataHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[14];
          members[0] = new org.omg.CORBA.StructMember("record_datetime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[1] = new org.omg.CORBA.StructMember("id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("status", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("latitude", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[5] = new org.omg.CORBA.StructMember("longitude", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[6] = new org.omg.CORBA.StructMember("dbt_1m_f", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[7] = new org.omg.CORBA.StructMember("dbt_1m_f_unit", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[8] = new org.omg.CORBA.StructMember("tb1_rainfall_5min_total_f", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[9] = new org.omg.CORBA.StructMember("tb1_rainfall_5min_total_f_unit", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[10] = new org.omg.CORBA.StructMember("tb1_rainfall_30min_total_f", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[11] = new org.omg.CORBA.StructMember("tb1_rainfall_30min_total_f_unit", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[12] = new org.omg.CORBA.StructMember("tb1_rainfall_1hr_total_f", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[13] = new org.omg.CORBA.StructMember("tb1_rainfall_1hr_total_f_unit", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "structNEAWeatherData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/structNEAWeatherData:1.0";
  }
}
