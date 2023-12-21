package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147/itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structNEAAmbientPSI
 * <li> <b>Repository Id</b> IDL:itransport/structNEAAmbientPSI:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structNEAAmbientPSI {
  ...
};
 * </pre>
 */
public final class structNEAAmbientPSIHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structNEAAmbientPSI read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.structNEAAmbientPSI _result = new itransport.structNEAAmbientPSI();
    _result.record_datetime = _input.read_longlong();
    _result.id = _input.read_string();
    _result.name = _input.read_string();
    _result.status = _input.read_string();
    _result.latitude = _input.read_float();
    _result.longitude = _input.read_float();
    _result.npsi = _input.read_float();
    _result.npsi_co = _input.read_float();
    _result.npsi_so2 = _input.read_float();
    _result.npsi_no2 = _input.read_float();
    _result.npsi_o3 = _input.read_float();
    _result.npsi_pm10 = _input.read_float();
    _result.npsi_pm25 = _input.read_float();
    _result.npsi_pm25_3hr = _input.read_float();
    _result.no2_1hr_max = _input.read_float();
    _result.no2_1hr_max_unit = _input.read_string();
    _result.o3_8hr_max = _input.read_float();
    _result.o3_8hr_max_unit = _input.read_string();
    _result.so2_24hr = _input.read_float();
    _result.so2_24hr_unit = _input.read_string();
    _result.pm25_24hr = _input.read_float();
    _result.pm25_24hr_unit = _input.read_string();
    _result.pm10_24hr = _input.read_float();
    _result.pm10_24hr_unit = _input.read_string();
    _result.co_8hr_max = _input.read_float();
    _result.co_8hr_max_unit = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structNEAAmbientPSI _vis_value) {
    _output.write_longlong((long)_vis_value.record_datetime);
    _output.write_string((java.lang.String)_vis_value.id);
    _output.write_string((java.lang.String)_vis_value.name);
    _output.write_string((java.lang.String)_vis_value.status);
    _output.write_float((float)_vis_value.latitude);
    _output.write_float((float)_vis_value.longitude);
    _output.write_float((float)_vis_value.npsi);
    _output.write_float((float)_vis_value.npsi_co);
    _output.write_float((float)_vis_value.npsi_so2);
    _output.write_float((float)_vis_value.npsi_no2);
    _output.write_float((float)_vis_value.npsi_o3);
    _output.write_float((float)_vis_value.npsi_pm10);
    _output.write_float((float)_vis_value.npsi_pm25);
    _output.write_float((float)_vis_value.npsi_pm25_3hr);
    _output.write_float((float)_vis_value.no2_1hr_max);
    _output.write_string((java.lang.String)_vis_value.no2_1hr_max_unit);
    _output.write_float((float)_vis_value.o3_8hr_max);
    _output.write_string((java.lang.String)_vis_value.o3_8hr_max_unit);
    _output.write_float((float)_vis_value.so2_24hr);
    _output.write_string((java.lang.String)_vis_value.so2_24hr_unit);
    _output.write_float((float)_vis_value.pm25_24hr);
    _output.write_string((java.lang.String)_vis_value.pm25_24hr_unit);
    _output.write_float((float)_vis_value.pm10_24hr);
    _output.write_string((java.lang.String)_vis_value.pm10_24hr_unit);
    _output.write_float((float)_vis_value.co_8hr_max);
    _output.write_string((java.lang.String)_vis_value.co_8hr_max_unit);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structNEAAmbientPSI _vis_value) {
    any.insert_Streamable(new itransport.structNEAAmbientPSIHolder(_vis_value));
  }

  public static itransport.structNEAAmbientPSI extract (final org.omg.CORBA.Any any) {
    itransport.structNEAAmbientPSI _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.structNEAAmbientPSIHolder _vis_holder = new itransport.structNEAAmbientPSIHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.structNEAAmbientPSIHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[26];
          members[0] = new org.omg.CORBA.StructMember("record_datetime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[1] = new org.omg.CORBA.StructMember("id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("status", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("latitude", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[5] = new org.omg.CORBA.StructMember("longitude", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[6] = new org.omg.CORBA.StructMember("npsi", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[7] = new org.omg.CORBA.StructMember("npsi_co", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[8] = new org.omg.CORBA.StructMember("npsi_so2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[9] = new org.omg.CORBA.StructMember("npsi_no2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[10] = new org.omg.CORBA.StructMember("npsi_o3", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[11] = new org.omg.CORBA.StructMember("npsi_pm10", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[12] = new org.omg.CORBA.StructMember("npsi_pm25", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[13] = new org.omg.CORBA.StructMember("npsi_pm25_3hr", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[14] = new org.omg.CORBA.StructMember("no2_1hr_max", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[15] = new org.omg.CORBA.StructMember("no2_1hr_max_unit", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[16] = new org.omg.CORBA.StructMember("o3_8hr_max", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[17] = new org.omg.CORBA.StructMember("o3_8hr_max_unit", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[18] = new org.omg.CORBA.StructMember("so2_24hr", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[19] = new org.omg.CORBA.StructMember("so2_24hr_unit", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[20] = new org.omg.CORBA.StructMember("pm25_24hr", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[21] = new org.omg.CORBA.StructMember("pm25_24hr_unit", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[22] = new org.omg.CORBA.StructMember("pm10_24hr", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[23] = new org.omg.CORBA.StructMember("pm10_24hr_unit", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[24] = new org.omg.CORBA.StructMember("co_8hr_max", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[25] = new org.omg.CORBA.StructMember("co_8hr_max_unit", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "structNEAAmbientPSI", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/structNEAAmbientPSI:1.0";
  }
}
