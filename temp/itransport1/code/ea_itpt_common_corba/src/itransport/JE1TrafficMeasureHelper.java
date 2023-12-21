package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/je1_oie_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::JE1TrafficMeasure
 * <li> <b>Repository Id</b> IDL:itransport/JE1TrafficMeasure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct JE1TrafficMeasure {
  ...
};
 * </pre>
 */
public final class JE1TrafficMeasureHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.JE1TrafficMeasure read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.JE1TrafficMeasure _result = new itransport.JE1TrafficMeasure();
    _result.dateTime = _input.read_longlong();
    _result.LinkID = _input.read_long();
    _result.averageSpeed = _input.read_float();
    _result.Volume = _input.read_long();
    _result.Occupancy = _input.read_float();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.JE1TrafficMeasure _vis_value) {
    _output.write_longlong((long)_vis_value.dateTime);
    _output.write_long((int)_vis_value.LinkID);
    _output.write_float((float)_vis_value.averageSpeed);
    _output.write_long((int)_vis_value.Volume);
    _output.write_float((float)_vis_value.Occupancy);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.JE1TrafficMeasure _vis_value) {
    any.insert_Streamable(new itransport.JE1TrafficMeasureHolder(_vis_value));
  }

  public static itransport.JE1TrafficMeasure extract (final org.omg.CORBA.Any any) {
    itransport.JE1TrafficMeasure _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.JE1TrafficMeasureHolder _vis_holder = new itransport.JE1TrafficMeasureHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.JE1TrafficMeasureHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[5];
          members[0] = new org.omg.CORBA.StructMember("dateTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[1] = new org.omg.CORBA.StructMember("LinkID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("averageSpeed", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[3] = new org.omg.CORBA.StructMember("Volume", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[4] = new org.omg.CORBA.StructMember("Occupancy", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          _type = _orb().create_struct_tc(id(), "JE1TrafficMeasure", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/JE1TrafficMeasure:1.0";
  }
}
