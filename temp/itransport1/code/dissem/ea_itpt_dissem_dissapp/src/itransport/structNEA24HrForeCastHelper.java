package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/itpt_workspace/OIM_main/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structNEA24HrForeCast
 * <li> <b>Repository Id</b> IDL:itransport/structNEA24HrForeCast:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structNEA24HrForeCast {
  ...
};
 * </pre>
 */
public final class structNEA24HrForeCastHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structNEA24HrForeCast read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.structNEA24HrForeCast _result = new itransport.structNEA24HrForeCast();
    _result.FORECAST_DATETIME = _input.read_longlong();
    _result.TEMPERATURE_HIGH = _input.read_float();
    _result.TEMPERATURE_LOW = _input.read_float();
    _result.TEMPERATURE_UNIT = _input.read_string();
    _result.RELATIVE_HUMIDITY_HIGH = _input.read_float();
    _result.RELATIVE_HUMIDITY_LOW = _input.read_float();
    _result.RELATIVE_HUMIDITY_UNIT = _input.read_string();
    _result.WIND_DIRECTION = _input.read_string();
    _result.WIND_SPEED = _input.read_string();
    _result.FORECAST_WHOLE_SINGPAORE = _input.read_string();
    _result.FORECAST_TEXT = _input.read_string();
    _result.FORECAST_PAST = _input.read_string();
    _result.NIGHT_PERIOD = _input.read_string();
    _result.NIGHT_WF_EAST = _input.read_string();
    _result.NIGHT_WF_WEST = _input.read_string();
    _result.NIGHT_WF_NORTH = _input.read_string();
    _result.NIGHT_WF_SOUTH = _input.read_string();
    _result.NIGHT_WF_CENTRAL = _input.read_string();
    _result.MORNING_PERIOD = _input.read_string();
    _result.MORNING_WF_EAST = _input.read_string();
    _result.MORNING_WF_WEST = _input.read_string();
    _result.MORNING_WF_NORTH = _input.read_string();
    _result.MORNING_WF_SOUTH = _input.read_string();
    _result.MORNING_WF_CENTRAL = _input.read_string();
    _result.AFTERNOON_WF_PERIOD = _input.read_string();
    _result.AFTERNOON_WF_EAST = _input.read_string();
    _result.AFTERNOON_WF_WEST = _input.read_string();
    _result.AFTERNOON_WF_NORTH = _input.read_string();
    _result.AFTERNOON_WF_SOUTH = _input.read_string();
    _result.AFTERNOON_WF_CENTRAL = _input.read_string();
    _result.NEXT_NIGHT_WF_PERIOD = _input.read_string();
    _result.NEXT_NIGHT_WF_EAST = _input.read_string();
    _result.NEXT_NIGHT_WF_WEST = _input.read_string();
    _result.NEXT_NIGHT_WF_NORTH = _input.read_string();
    _result.NEXT_NIGHT_WF_SOUTH = _input.read_string();
    _result.NEXT_NIGHT_WF_CENTRAL = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structNEA24HrForeCast _vis_value) {
    _output.write_longlong((long)_vis_value.FORECAST_DATETIME);
    _output.write_float((float)_vis_value.TEMPERATURE_HIGH);
    _output.write_float((float)_vis_value.TEMPERATURE_LOW);
    _output.write_string((java.lang.String)_vis_value.TEMPERATURE_UNIT);
    _output.write_float((float)_vis_value.RELATIVE_HUMIDITY_HIGH);
    _output.write_float((float)_vis_value.RELATIVE_HUMIDITY_LOW);
    _output.write_string((java.lang.String)_vis_value.RELATIVE_HUMIDITY_UNIT);
    _output.write_string((java.lang.String)_vis_value.WIND_DIRECTION);
    _output.write_string((java.lang.String)_vis_value.WIND_SPEED);
    _output.write_string((java.lang.String)_vis_value.FORECAST_WHOLE_SINGPAORE);
    _output.write_string((java.lang.String)_vis_value.FORECAST_TEXT);
    _output.write_string((java.lang.String)_vis_value.FORECAST_PAST);
    _output.write_string((java.lang.String)_vis_value.NIGHT_PERIOD);
    _output.write_string((java.lang.String)_vis_value.NIGHT_WF_EAST);
    _output.write_string((java.lang.String)_vis_value.NIGHT_WF_WEST);
    _output.write_string((java.lang.String)_vis_value.NIGHT_WF_NORTH);
    _output.write_string((java.lang.String)_vis_value.NIGHT_WF_SOUTH);
    _output.write_string((java.lang.String)_vis_value.NIGHT_WF_CENTRAL);
    _output.write_string((java.lang.String)_vis_value.MORNING_PERIOD);
    _output.write_string((java.lang.String)_vis_value.MORNING_WF_EAST);
    _output.write_string((java.lang.String)_vis_value.MORNING_WF_WEST);
    _output.write_string((java.lang.String)_vis_value.MORNING_WF_NORTH);
    _output.write_string((java.lang.String)_vis_value.MORNING_WF_SOUTH);
    _output.write_string((java.lang.String)_vis_value.MORNING_WF_CENTRAL);
    _output.write_string((java.lang.String)_vis_value.AFTERNOON_WF_PERIOD);
    _output.write_string((java.lang.String)_vis_value.AFTERNOON_WF_EAST);
    _output.write_string((java.lang.String)_vis_value.AFTERNOON_WF_WEST);
    _output.write_string((java.lang.String)_vis_value.AFTERNOON_WF_NORTH);
    _output.write_string((java.lang.String)_vis_value.AFTERNOON_WF_SOUTH);
    _output.write_string((java.lang.String)_vis_value.AFTERNOON_WF_CENTRAL);
    _output.write_string((java.lang.String)_vis_value.NEXT_NIGHT_WF_PERIOD);
    _output.write_string((java.lang.String)_vis_value.NEXT_NIGHT_WF_EAST);
    _output.write_string((java.lang.String)_vis_value.NEXT_NIGHT_WF_WEST);
    _output.write_string((java.lang.String)_vis_value.NEXT_NIGHT_WF_NORTH);
    _output.write_string((java.lang.String)_vis_value.NEXT_NIGHT_WF_SOUTH);
    _output.write_string((java.lang.String)_vis_value.NEXT_NIGHT_WF_CENTRAL);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structNEA24HrForeCast _vis_value) {
    any.insert_Streamable(new itransport.structNEA24HrForeCastHolder(_vis_value));
  }

  public static itransport.structNEA24HrForeCast extract (final org.omg.CORBA.Any any) {
    itransport.structNEA24HrForeCast _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.structNEA24HrForeCastHolder _vis_holder = new itransport.structNEA24HrForeCastHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.structNEA24HrForeCastHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[36];
          members[0] = new org.omg.CORBA.StructMember("FORECAST_DATETIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[1] = new org.omg.CORBA.StructMember("TEMPERATURE_HIGH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[2] = new org.omg.CORBA.StructMember("TEMPERATURE_LOW", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[3] = new org.omg.CORBA.StructMember("TEMPERATURE_UNIT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("RELATIVE_HUMIDITY_HIGH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[5] = new org.omg.CORBA.StructMember("RELATIVE_HUMIDITY_LOW", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[6] = new org.omg.CORBA.StructMember("RELATIVE_HUMIDITY_UNIT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("WIND_DIRECTION", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[8] = new org.omg.CORBA.StructMember("WIND_SPEED", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[9] = new org.omg.CORBA.StructMember("FORECAST_WHOLE_SINGPAORE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[10] = new org.omg.CORBA.StructMember("FORECAST_TEXT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[11] = new org.omg.CORBA.StructMember("FORECAST_PAST", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[12] = new org.omg.CORBA.StructMember("NIGHT_PERIOD", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[13] = new org.omg.CORBA.StructMember("NIGHT_WF_EAST", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[14] = new org.omg.CORBA.StructMember("NIGHT_WF_WEST", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[15] = new org.omg.CORBA.StructMember("NIGHT_WF_NORTH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[16] = new org.omg.CORBA.StructMember("NIGHT_WF_SOUTH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[17] = new org.omg.CORBA.StructMember("NIGHT_WF_CENTRAL", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[18] = new org.omg.CORBA.StructMember("MORNING_PERIOD", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[19] = new org.omg.CORBA.StructMember("MORNING_WF_EAST", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[20] = new org.omg.CORBA.StructMember("MORNING_WF_WEST", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[21] = new org.omg.CORBA.StructMember("MORNING_WF_NORTH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[22] = new org.omg.CORBA.StructMember("MORNING_WF_SOUTH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[23] = new org.omg.CORBA.StructMember("MORNING_WF_CENTRAL", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[24] = new org.omg.CORBA.StructMember("AFTERNOON_WF_PERIOD", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[25] = new org.omg.CORBA.StructMember("AFTERNOON_WF_EAST", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[26] = new org.omg.CORBA.StructMember("AFTERNOON_WF_WEST", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[27] = new org.omg.CORBA.StructMember("AFTERNOON_WF_NORTH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[28] = new org.omg.CORBA.StructMember("AFTERNOON_WF_SOUTH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[29] = new org.omg.CORBA.StructMember("AFTERNOON_WF_CENTRAL", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[30] = new org.omg.CORBA.StructMember("NEXT_NIGHT_WF_PERIOD", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[31] = new org.omg.CORBA.StructMember("NEXT_NIGHT_WF_EAST", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[32] = new org.omg.CORBA.StructMember("NEXT_NIGHT_WF_WEST", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[33] = new org.omg.CORBA.StructMember("NEXT_NIGHT_WF_NORTH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[34] = new org.omg.CORBA.StructMember("NEXT_NIGHT_WF_SOUTH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[35] = new org.omg.CORBA.StructMember("NEXT_NIGHT_WF_CENTRAL", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "structNEA24HrForeCast", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/structNEA24HrForeCast:1.0";
  }
}
