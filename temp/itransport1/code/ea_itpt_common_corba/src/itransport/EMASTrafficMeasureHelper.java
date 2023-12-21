package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EMASTrafficMeasure
 * <li> <b>Repository Id</b> IDL:itransport/EMASTrafficMeasure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EMASTrafficMeasure {
  ...
};
 * </pre>
 */
public final class EMASTrafficMeasureHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.EMASTrafficMeasure read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.EMASTrafficMeasure _result = new itransport.EMASTrafficMeasure();
    _result.LinkId = _input.read_long();
    _result.dateTime = _input.read_longlong();
    _result.countingStation = _input.read_string();
    _result.FlowForAllVehicles = _input.read_ushort();
    _result.AverageOccupancyRate = _input.read_float();
    _result.AverageSpeed = _input.read_ushort();
    _result.AverageHeadway = _input.read_ushort();
    _result.AverageDelay = _input.read_ushort();
    _result.AverageVehicleLength = _input.read_ushort();
    _result.FlowOfClass1Vehicle = _input.read_ushort();
    _result.FlowOfClass2Vehicle = _input.read_ushort();
    _result.FlowOfClass3Vehicle = _input.read_ushort();
    _result.FlowOfClass4Vehicle = _input.read_ushort();
    _result.FlowOfClass5Vehicle = _input.read_ushort();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.EMASTrafficMeasure _vis_value) {
    _output.write_long((int)_vis_value.LinkId);
    _output.write_longlong((long)_vis_value.dateTime);
    _output.write_string((java.lang.String)_vis_value.countingStation);
    _output.write_ushort((short)_vis_value.FlowForAllVehicles);
    _output.write_float((float)_vis_value.AverageOccupancyRate);
    _output.write_ushort((short)_vis_value.AverageSpeed);
    _output.write_ushort((short)_vis_value.AverageHeadway);
    _output.write_ushort((short)_vis_value.AverageDelay);
    _output.write_ushort((short)_vis_value.AverageVehicleLength);
    _output.write_ushort((short)_vis_value.FlowOfClass1Vehicle);
    _output.write_ushort((short)_vis_value.FlowOfClass2Vehicle);
    _output.write_ushort((short)_vis_value.FlowOfClass3Vehicle);
    _output.write_ushort((short)_vis_value.FlowOfClass4Vehicle);
    _output.write_ushort((short)_vis_value.FlowOfClass5Vehicle);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.EMASTrafficMeasure _vis_value) {
    any.insert_Streamable(new itransport.EMASTrafficMeasureHolder(_vis_value));
  }

  public static itransport.EMASTrafficMeasure extract (final org.omg.CORBA.Any any) {
    itransport.EMASTrafficMeasure _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.EMASTrafficMeasureHolder _vis_holder = new itransport.EMASTrafficMeasureHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.EMASTrafficMeasureHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("LinkId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("dateTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[2] = new org.omg.CORBA.StructMember("countingStation", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("FlowForAllVehicles", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[4] = new org.omg.CORBA.StructMember("AverageOccupancyRate", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[5] = new org.omg.CORBA.StructMember("AverageSpeed", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[6] = new org.omg.CORBA.StructMember("AverageHeadway", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[7] = new org.omg.CORBA.StructMember("AverageDelay", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[8] = new org.omg.CORBA.StructMember("AverageVehicleLength", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[9] = new org.omg.CORBA.StructMember("FlowOfClass1Vehicle", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[10] = new org.omg.CORBA.StructMember("FlowOfClass2Vehicle", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[11] = new org.omg.CORBA.StructMember("FlowOfClass3Vehicle", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[12] = new org.omg.CORBA.StructMember("FlowOfClass4Vehicle", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[13] = new org.omg.CORBA.StructMember("FlowOfClass5Vehicle", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          _type = _orb().create_struct_tc(id(), "EMASTrafficMeasure", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/EMASTrafficMeasure:1.0";
  }
}
