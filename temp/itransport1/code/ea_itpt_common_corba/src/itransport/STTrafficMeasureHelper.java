package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::STTrafficMeasure
 * <li> <b>Repository Id</b> IDL:itransport/STTrafficMeasure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct STTrafficMeasure {
  ...
};
 * </pre>
 */
public final class STTrafficMeasureHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.STTrafficMeasure read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.STTrafficMeasure _result = new itransport.STTrafficMeasure();
    _result.LinkId = _input.read_long();
    _result.dateTime = _input.read_longlong();
    _result.laneID = _input.read_short();
    _result.averageSpeed = _input.read_ushort();
    _result.averageOccupancy = _input.read_float();
    _result.averageHeadway = _input.read_ushort();
    _result.totalVolumn = _input.read_ushort();
    _result.class1Volumn = _input.read_ushort();
    _result.class2Volumn = _input.read_ushort();
    _result.class3Volumn = _input.read_ushort();
    _result.class4Volumn = _input.read_ushort();
    _result.class5Volumn = _input.read_ushort();
    _result.tunnelID = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.STTrafficMeasure _vis_value) {
    _output.write_long((int)_vis_value.LinkId);
    _output.write_longlong((long)_vis_value.dateTime);
    _output.write_short((short)_vis_value.laneID);
    _output.write_ushort((short)_vis_value.averageSpeed);
    _output.write_float((float)_vis_value.averageOccupancy);
    _output.write_ushort((short)_vis_value.averageHeadway);
    _output.write_ushort((short)_vis_value.totalVolumn);
    _output.write_ushort((short)_vis_value.class1Volumn);
    _output.write_ushort((short)_vis_value.class2Volumn);
    _output.write_ushort((short)_vis_value.class3Volumn);
    _output.write_ushort((short)_vis_value.class4Volumn);
    _output.write_ushort((short)_vis_value.class5Volumn);
    _output.write_string((java.lang.String)_vis_value.tunnelID);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.STTrafficMeasure _vis_value) {
    any.insert_Streamable(new itransport.STTrafficMeasureHolder(_vis_value));
  }

  public static itransport.STTrafficMeasure extract (final org.omg.CORBA.Any any) {
    itransport.STTrafficMeasure _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.STTrafficMeasureHolder _vis_holder = new itransport.STTrafficMeasureHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.STTrafficMeasureHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[13];
          members[0] = new org.omg.CORBA.StructMember("LinkId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("dateTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[2] = new org.omg.CORBA.StructMember("laneID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[3] = new org.omg.CORBA.StructMember("averageSpeed", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[4] = new org.omg.CORBA.StructMember("averageOccupancy", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[5] = new org.omg.CORBA.StructMember("averageHeadway", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[6] = new org.omg.CORBA.StructMember("totalVolumn", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[7] = new org.omg.CORBA.StructMember("class1Volumn", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[8] = new org.omg.CORBA.StructMember("class2Volumn", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[9] = new org.omg.CORBA.StructMember("class3Volumn", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[10] = new org.omg.CORBA.StructMember("class4Volumn", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[11] = new org.omg.CORBA.StructMember("class5Volumn", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[12] = new org.omg.CORBA.StructMember("tunnelID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "STTrafficMeasure", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/STTrafficMeasure:1.0";
  }
}
