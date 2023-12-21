package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/ts_oie_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TSTrafficMeasure
 * <li> <b>Repository Id</b> IDL:itransport/TSTrafficMeasure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TSTrafficMeasure {
  ...
};
 * </pre>
 */
public final class TSTrafficMeasureHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.TSTrafficMeasure read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.TSTrafficMeasure _result = new itransport.TSTrafficMeasure();
    _result.linkID = _input.read_long();
    _result.computedDate = _input.read_longlong();
    _result.averageSpeed = _input.read_float();
    _result.straightThroughSpeed = _input.read_float();
    _result.rightTurnSpeed = _input.read_float();
    _result.leftTurnSpeed = _input.read_float();
    _result.sampleSize = _input.read_long();
    _result.standardDeviation = _input.read_float();
    _result.confidenceLevel = _input.read_float();
    _result.reconstitution = _input.read_short();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.TSTrafficMeasure _vis_value) {
    _output.write_long((int)_vis_value.linkID);
    _output.write_longlong((long)_vis_value.computedDate);
    _output.write_float((float)_vis_value.averageSpeed);
    _output.write_float((float)_vis_value.straightThroughSpeed);
    _output.write_float((float)_vis_value.rightTurnSpeed);
    _output.write_float((float)_vis_value.leftTurnSpeed);
    _output.write_long((int)_vis_value.sampleSize);
    _output.write_float((float)_vis_value.standardDeviation);
    _output.write_float((float)_vis_value.confidenceLevel);
    _output.write_short((short)_vis_value.reconstitution);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.TSTrafficMeasure _vis_value) {
    any.insert_Streamable(new itransport.TSTrafficMeasureHolder(_vis_value));
  }

  public static itransport.TSTrafficMeasure extract (final org.omg.CORBA.Any any) {
    itransport.TSTrafficMeasure _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.TSTrafficMeasureHolder _vis_holder = new itransport.TSTrafficMeasureHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.TSTrafficMeasureHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[10];
          members[0] = new org.omg.CORBA.StructMember("linkID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("computedDate", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[2] = new org.omg.CORBA.StructMember("averageSpeed", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[3] = new org.omg.CORBA.StructMember("straightThroughSpeed", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[4] = new org.omg.CORBA.StructMember("rightTurnSpeed", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[5] = new org.omg.CORBA.StructMember("leftTurnSpeed", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[6] = new org.omg.CORBA.StructMember("sampleSize", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[7] = new org.omg.CORBA.StructMember("standardDeviation", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[8] = new org.omg.CORBA.StructMember("confidenceLevel", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[9] = new org.omg.CORBA.StructMember("reconstitution", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          _type = _orb().create_struct_tc(id(), "TSTrafficMeasure", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/TSTrafficMeasure:1.0";
  }
}
