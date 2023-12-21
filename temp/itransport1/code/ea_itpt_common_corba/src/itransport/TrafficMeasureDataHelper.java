package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TrafficMeasureData
 * <li> <b>Repository Id</b> IDL:itransport/TrafficMeasureData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TrafficMeasureData {
  ...
};
 * </pre>
 */
public final class TrafficMeasureDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.TrafficMeasureData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.TrafficMeasureData _result = new itransport.TrafficMeasureData();
    _result.equipID = _input.read_string();
    _result.detTime = _input.read_longlong();
    _result.laneID = _input.read_short();
    _result.laneType = _input.read_short();
    _result.measureType = _input.read_short();
    _result.averageSpeed = _input.read_float();
    _result.averageOccupancy = _input.read_ushort();
    _result.averageHeadway = _input.read_float();
    _result.volume = _input.read_ulong();
    _result.classCount0 = _input.read_ushort();
    _result.classCount1 = _input.read_ushort();
    _result.classCount2 = _input.read_ushort();
    _result.classCount3 = _input.read_ushort();
    _result.classCount4 = _input.read_ushort();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.TrafficMeasureData _vis_value) {
    _output.write_string((java.lang.String)_vis_value.equipID);
    _output.write_longlong((long)_vis_value.detTime);
    _output.write_short((short)_vis_value.laneID);
    _output.write_short((short)_vis_value.laneType);
    _output.write_short((short)_vis_value.measureType);
    _output.write_float((float)_vis_value.averageSpeed);
    _output.write_ushort((short)_vis_value.averageOccupancy);
    _output.write_float((float)_vis_value.averageHeadway);
    _output.write_ulong((int)_vis_value.volume);
    _output.write_ushort((short)_vis_value.classCount0);
    _output.write_ushort((short)_vis_value.classCount1);
    _output.write_ushort((short)_vis_value.classCount2);
    _output.write_ushort((short)_vis_value.classCount3);
    _output.write_ushort((short)_vis_value.classCount4);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.TrafficMeasureData _vis_value) {
    any.insert_Streamable(new itransport.TrafficMeasureDataHolder(_vis_value));
  }

  public static itransport.TrafficMeasureData extract (final org.omg.CORBA.Any any) {
    itransport.TrafficMeasureData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.TrafficMeasureDataHolder _vis_holder = new itransport.TrafficMeasureDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.TrafficMeasureDataHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("equipID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("detTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[2] = new org.omg.CORBA.StructMember("laneID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[3] = new org.omg.CORBA.StructMember("laneType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[4] = new org.omg.CORBA.StructMember("measureType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[5] = new org.omg.CORBA.StructMember("averageSpeed", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[6] = new org.omg.CORBA.StructMember("averageOccupancy", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[7] = new org.omg.CORBA.StructMember("averageHeadway", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[8] = new org.omg.CORBA.StructMember("volume", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ulong), null);
          members[9] = new org.omg.CORBA.StructMember("classCount0", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[10] = new org.omg.CORBA.StructMember("classCount1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[11] = new org.omg.CORBA.StructMember("classCount2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[12] = new org.omg.CORBA.StructMember("classCount3", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[13] = new org.omg.CORBA.StructMember("classCount4", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          _type = _orb().create_struct_tc(id(), "TrafficMeasureData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/TrafficMeasureData:1.0";
  }
}
