package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/itpt_workspace/OIM_main/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structNEA4DaysOutlook
 * <li> <b>Repository Id</b> IDL:itransport/structNEA4DaysOutlook:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structNEA4DaysOutlook {
  ...
};
 * </pre>
 */
public final class structNEA4DaysOutlookHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structNEA4DaysOutlook read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.structNEA4DaysOutlook _result = new itransport.structNEA4DaysOutlook();
    _result.FORECAST_DATETIME = _input.read_longlong();
    _result.DAY1 = _input.read_string();
    _result.DAY1_FORECAST_TEXT = _input.read_string();
    _result.DAY1_FORECAST = _input.read_string();
    _result.DAY1_TEMPERATURE_HIGH = _input.read_float();
    _result.DAY1_TEMPERATURE_LOW = _input.read_float();
    _result.DAY1_TEMPERATURE_UNIT = _input.read_string();
    _result.DAY1_RELATIVE_HUMIDITY_HIGH = _input.read_float();
    _result.DAY1_RELATIVE_HUMIDITY_LOW = _input.read_float();
    _result.DAY1_RELATIVE_HUMIDITY_UNIT = _input.read_string();
    _result.DAY1_WIND_DIRECTION = _input.read_string();
    _result.DAY1_WIND_SPEED = _input.read_string();
    _result.DAY2 = _input.read_string();
    _result.DAY2_FORECAST_TEXT = _input.read_string();
    _result.DAY2_FORECAST = _input.read_string();
    _result.DAY2_TEMPERATURE_HIGH = _input.read_float();
    _result.DAY2_TEMPERATURE_LOW = _input.read_float();
    _result.DAY2_TEMPERATURE_UNIT = _input.read_string();
    _result.DAY2_RELATIVE_HUMIDITY_HIGH = _input.read_float();
    _result.DAY2_RELATIVE_HUMIDITY_LOW = _input.read_float();
    _result.DAY2_RELATIVE_HUMIDITY_UNIT = _input.read_string();
    _result.DAY2_WIND_DIRECTION = _input.read_string();
    _result.DAY2_WIND_SPEED = _input.read_string();
    _result.DAY3 = _input.read_string();
    _result.DAY3_FORECAST_TEXT = _input.read_string();
    _result.DAY3_FORECAST = _input.read_string();
    _result.DAY3_TEMPERATURE_HIGH = _input.read_float();
    _result.DAY3_TEMPERATURE_LOW = _input.read_float();
    _result.DAY3_TEMPERATURE_UNIT = _input.read_string();
    _result.DAY3_RELATIVE_HUMIDITY_HIGH = _input.read_float();
    _result.DAY3_RELATIVE_HUMIDITY_LOW = _input.read_float();
    _result.DAY3_RELATIVE_HUMIDITY_UNIT = _input.read_string();
    _result.DAY3_WIND_DIRECTION = _input.read_string();
    _result.DAY3_WIND_SPEED = _input.read_string();
    _result.DAY4 = _input.read_string();
    _result.DAY4_FORECAST_TEXT = _input.read_string();
    _result.DAY4_FORECAST = _input.read_string();
    _result.DAY4_TEMPERATURE_HIGH = _input.read_float();
    _result.DAY4_TEMPERATURE_LOW = _input.read_float();
    _result.DAY4_TEMPERATURE_UNIT = _input.read_string();
    _result.DAY4_RELATIVE_HUMIDITY_HIGH = _input.read_float();
    _result.DAY4_RELATIVE_HUMIDITY_LOW = _input.read_float();
    _result.DAY4_RELATIVE_HUMIDITY_UNIT = _input.read_string();
    _result.DAY4_WIND_DIRECTION = _input.read_string();
    _result.DAY4_WIND_SPEED = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structNEA4DaysOutlook _vis_value) {
    _output.write_longlong((long)_vis_value.FORECAST_DATETIME);
    _output.write_string((java.lang.String)_vis_value.DAY1);
    _output.write_string((java.lang.String)_vis_value.DAY1_FORECAST_TEXT);
    _output.write_string((java.lang.String)_vis_value.DAY1_FORECAST);
    _output.write_float((float)_vis_value.DAY1_TEMPERATURE_HIGH);
    _output.write_float((float)_vis_value.DAY1_TEMPERATURE_LOW);
    _output.write_string((java.lang.String)_vis_value.DAY1_TEMPERATURE_UNIT);
    _output.write_float((float)_vis_value.DAY1_RELATIVE_HUMIDITY_HIGH);
    _output.write_float((float)_vis_value.DAY1_RELATIVE_HUMIDITY_LOW);
    _output.write_string((java.lang.String)_vis_value.DAY1_RELATIVE_HUMIDITY_UNIT);
    _output.write_string((java.lang.String)_vis_value.DAY1_WIND_DIRECTION);
    _output.write_string((java.lang.String)_vis_value.DAY1_WIND_SPEED);
    _output.write_string((java.lang.String)_vis_value.DAY2);
    _output.write_string((java.lang.String)_vis_value.DAY2_FORECAST_TEXT);
    _output.write_string((java.lang.String)_vis_value.DAY2_FORECAST);
    _output.write_float((float)_vis_value.DAY2_TEMPERATURE_HIGH);
    _output.write_float((float)_vis_value.DAY2_TEMPERATURE_LOW);
    _output.write_string((java.lang.String)_vis_value.DAY2_TEMPERATURE_UNIT);
    _output.write_float((float)_vis_value.DAY2_RELATIVE_HUMIDITY_HIGH);
    _output.write_float((float)_vis_value.DAY2_RELATIVE_HUMIDITY_LOW);
    _output.write_string((java.lang.String)_vis_value.DAY2_RELATIVE_HUMIDITY_UNIT);
    _output.write_string((java.lang.String)_vis_value.DAY2_WIND_DIRECTION);
    _output.write_string((java.lang.String)_vis_value.DAY2_WIND_SPEED);
    _output.write_string((java.lang.String)_vis_value.DAY3);
    _output.write_string((java.lang.String)_vis_value.DAY3_FORECAST_TEXT);
    _output.write_string((java.lang.String)_vis_value.DAY3_FORECAST);
    _output.write_float((float)_vis_value.DAY3_TEMPERATURE_HIGH);
    _output.write_float((float)_vis_value.DAY3_TEMPERATURE_LOW);
    _output.write_string((java.lang.String)_vis_value.DAY3_TEMPERATURE_UNIT);
    _output.write_float((float)_vis_value.DAY3_RELATIVE_HUMIDITY_HIGH);
    _output.write_float((float)_vis_value.DAY3_RELATIVE_HUMIDITY_LOW);
    _output.write_string((java.lang.String)_vis_value.DAY3_RELATIVE_HUMIDITY_UNIT);
    _output.write_string((java.lang.String)_vis_value.DAY3_WIND_DIRECTION);
    _output.write_string((java.lang.String)_vis_value.DAY3_WIND_SPEED);
    _output.write_string((java.lang.String)_vis_value.DAY4);
    _output.write_string((java.lang.String)_vis_value.DAY4_FORECAST_TEXT);
    _output.write_string((java.lang.String)_vis_value.DAY4_FORECAST);
    _output.write_float((float)_vis_value.DAY4_TEMPERATURE_HIGH);
    _output.write_float((float)_vis_value.DAY4_TEMPERATURE_LOW);
    _output.write_string((java.lang.String)_vis_value.DAY4_TEMPERATURE_UNIT);
    _output.write_float((float)_vis_value.DAY4_RELATIVE_HUMIDITY_HIGH);
    _output.write_float((float)_vis_value.DAY4_RELATIVE_HUMIDITY_LOW);
    _output.write_string((java.lang.String)_vis_value.DAY4_RELATIVE_HUMIDITY_UNIT);
    _output.write_string((java.lang.String)_vis_value.DAY4_WIND_DIRECTION);
    _output.write_string((java.lang.String)_vis_value.DAY4_WIND_SPEED);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structNEA4DaysOutlook _vis_value) {
    any.insert_Streamable(new itransport.structNEA4DaysOutlookHolder(_vis_value));
  }

  public static itransport.structNEA4DaysOutlook extract (final org.omg.CORBA.Any any) {
    itransport.structNEA4DaysOutlook _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.structNEA4DaysOutlookHolder _vis_holder = new itransport.structNEA4DaysOutlookHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.structNEA4DaysOutlookHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[45];
          members[0] = new org.omg.CORBA.StructMember("FORECAST_DATETIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[1] = new org.omg.CORBA.StructMember("DAY1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("DAY1_FORECAST_TEXT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("DAY1_FORECAST", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("DAY1_TEMPERATURE_HIGH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[5] = new org.omg.CORBA.StructMember("DAY1_TEMPERATURE_LOW", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[6] = new org.omg.CORBA.StructMember("DAY1_TEMPERATURE_UNIT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("DAY1_RELATIVE_HUMIDITY_HIGH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[8] = new org.omg.CORBA.StructMember("DAY1_RELATIVE_HUMIDITY_LOW", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[9] = new org.omg.CORBA.StructMember("DAY1_RELATIVE_HUMIDITY_UNIT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[10] = new org.omg.CORBA.StructMember("DAY1_WIND_DIRECTION", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[11] = new org.omg.CORBA.StructMember("DAY1_WIND_SPEED", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[12] = new org.omg.CORBA.StructMember("DAY2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[13] = new org.omg.CORBA.StructMember("DAY2_FORECAST_TEXT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[14] = new org.omg.CORBA.StructMember("DAY2_FORECAST", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[15] = new org.omg.CORBA.StructMember("DAY2_TEMPERATURE_HIGH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[16] = new org.omg.CORBA.StructMember("DAY2_TEMPERATURE_LOW", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[17] = new org.omg.CORBA.StructMember("DAY2_TEMPERATURE_UNIT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[18] = new org.omg.CORBA.StructMember("DAY2_RELATIVE_HUMIDITY_HIGH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[19] = new org.omg.CORBA.StructMember("DAY2_RELATIVE_HUMIDITY_LOW", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[20] = new org.omg.CORBA.StructMember("DAY2_RELATIVE_HUMIDITY_UNIT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[21] = new org.omg.CORBA.StructMember("DAY2_WIND_DIRECTION", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[22] = new org.omg.CORBA.StructMember("DAY2_WIND_SPEED", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[23] = new org.omg.CORBA.StructMember("DAY3", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[24] = new org.omg.CORBA.StructMember("DAY3_FORECAST_TEXT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[25] = new org.omg.CORBA.StructMember("DAY3_FORECAST", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[26] = new org.omg.CORBA.StructMember("DAY3_TEMPERATURE_HIGH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[27] = new org.omg.CORBA.StructMember("DAY3_TEMPERATURE_LOW", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[28] = new org.omg.CORBA.StructMember("DAY3_TEMPERATURE_UNIT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[29] = new org.omg.CORBA.StructMember("DAY3_RELATIVE_HUMIDITY_HIGH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[30] = new org.omg.CORBA.StructMember("DAY3_RELATIVE_HUMIDITY_LOW", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[31] = new org.omg.CORBA.StructMember("DAY3_RELATIVE_HUMIDITY_UNIT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[32] = new org.omg.CORBA.StructMember("DAY3_WIND_DIRECTION", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[33] = new org.omg.CORBA.StructMember("DAY3_WIND_SPEED", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[34] = new org.omg.CORBA.StructMember("DAY4", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[35] = new org.omg.CORBA.StructMember("DAY4_FORECAST_TEXT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[36] = new org.omg.CORBA.StructMember("DAY4_FORECAST", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[37] = new org.omg.CORBA.StructMember("DAY4_TEMPERATURE_HIGH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[38] = new org.omg.CORBA.StructMember("DAY4_TEMPERATURE_LOW", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[39] = new org.omg.CORBA.StructMember("DAY4_TEMPERATURE_UNIT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[40] = new org.omg.CORBA.StructMember("DAY4_RELATIVE_HUMIDITY_HIGH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[41] = new org.omg.CORBA.StructMember("DAY4_RELATIVE_HUMIDITY_LOW", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[42] = new org.omg.CORBA.StructMember("DAY4_RELATIVE_HUMIDITY_UNIT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[43] = new org.omg.CORBA.StructMember("DAY4_WIND_DIRECTION", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[44] = new org.omg.CORBA.StructMember("DAY4_WIND_SPEED", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "structNEA4DaysOutlook", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/structNEA4DaysOutlook:1.0";
  }
}
