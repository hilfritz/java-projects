package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EATrafficMeasure
 * <li> <b>Repository Id</b> IDL:itransport/ea/EATrafficMeasure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EATrafficMeasure {
  ...
};
 * </pre>
 */
public final class EATrafficMeasureHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ea.EATrafficMeasure read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.ea.EATrafficMeasure _result = new itransport.ea.EATrafficMeasure();
    _result.equipId = _input.read_string();
    _result.linkId = _input.read_long();
    _result.detTime = _input.read_longlong();
    _result.laneId = _input.read_short();
    _result.laneType = _input.read_short();
    _result.measureType = _input.read_short();
    _result.averageSpeed = _input.read_float();
    _result.averageOccupancy = _input.read_ushort();
    _result.averageHeadway = _input.read_float();
    _result.volume = _input.read_ulong();
    _result.classCount1 = _input.read_ushort();
    _result.classCount2 = _input.read_ushort();
    _result.classCount3 = _input.read_ushort();
    _result.classCount4 = _input.read_ushort();
    _result.classCount5 = _input.read_ushort();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ea.EATrafficMeasure _vis_value) {
    _output.write_string((java.lang.String)_vis_value.equipId);
    _output.write_long((int)_vis_value.linkId);
    _output.write_longlong((long)_vis_value.detTime);
    _output.write_short((short)_vis_value.laneId);
    _output.write_short((short)_vis_value.laneType);
    _output.write_short((short)_vis_value.measureType);
    _output.write_float((float)_vis_value.averageSpeed);
    _output.write_ushort((short)_vis_value.averageOccupancy);
    _output.write_float((float)_vis_value.averageHeadway);
    _output.write_ulong((int)_vis_value.volume);
    _output.write_ushort((short)_vis_value.classCount1);
    _output.write_ushort((short)_vis_value.classCount2);
    _output.write_ushort((short)_vis_value.classCount3);
    _output.write_ushort((short)_vis_value.classCount4);
    _output.write_ushort((short)_vis_value.classCount5);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ea.EATrafficMeasure _vis_value) {
    any.insert_Streamable(new itransport.ea.EATrafficMeasureHolder(_vis_value));
  }

  public static itransport.ea.EATrafficMeasure extract (final org.omg.CORBA.Any any) {
    itransport.ea.EATrafficMeasure _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ea.EATrafficMeasureHolder _vis_holder = new itransport.ea.EATrafficMeasureHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.ea.EATrafficMeasureHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[15];
          members[0] = new org.omg.CORBA.StructMember("equipId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("linkId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("detTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[3] = new org.omg.CORBA.StructMember("laneId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[4] = new org.omg.CORBA.StructMember("laneType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[5] = new org.omg.CORBA.StructMember("measureType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[6] = new org.omg.CORBA.StructMember("averageSpeed", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[7] = new org.omg.CORBA.StructMember("averageOccupancy", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[8] = new org.omg.CORBA.StructMember("averageHeadway", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[9] = new org.omg.CORBA.StructMember("volume", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ulong), null);
          members[10] = new org.omg.CORBA.StructMember("classCount1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[11] = new org.omg.CORBA.StructMember("classCount2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[12] = new org.omg.CORBA.StructMember("classCount3", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[13] = new org.omg.CORBA.StructMember("classCount4", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[14] = new org.omg.CORBA.StructMember("classCount5", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          _type = _orb().create_struct_tc(id(), "EATrafficMeasure", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ea/EATrafficMeasure:1.0";
  }
}
