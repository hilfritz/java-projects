package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/erp_oie_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ERPTrafficMeasure
 * <li> <b>Repository Id</b> IDL:itransport/ERPTrafficMeasure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ERPTrafficMeasure {
  ...
};
 * </pre>
 */
public final class ERPTrafficMeasureHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ERPTrafficMeasure read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.ERPTrafficMeasure _result = new itransport.ERPTrafficMeasure();
    _result.dateTime = _input.read_longlong();
    _result.LinkID = _input.read_long();
    _result.AverageSpeed = _input.read_long();
    _result.Volume = _input.read_long();
    _result.Occupancy = _input.read_float();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ERPTrafficMeasure _vis_value) {
    _output.write_longlong((long)_vis_value.dateTime);
    _output.write_long((int)_vis_value.LinkID);
    _output.write_long((int)_vis_value.AverageSpeed);
    _output.write_long((int)_vis_value.Volume);
    _output.write_float((float)_vis_value.Occupancy);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ERPTrafficMeasure _vis_value) {
    any.insert_Streamable(new itransport.ERPTrafficMeasureHolder(_vis_value));
  }

  public static itransport.ERPTrafficMeasure extract (final org.omg.CORBA.Any any) {
    itransport.ERPTrafficMeasure _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ERPTrafficMeasureHolder _vis_holder = new itransport.ERPTrafficMeasureHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.ERPTrafficMeasureHelper.read(any.create_input_stream());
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
          members[2] = new org.omg.CORBA.StructMember("AverageSpeed", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[3] = new org.omg.CORBA.StructMember("Volume", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[4] = new org.omg.CORBA.StructMember("Occupancy", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          _type = _orb().create_struct_tc(id(), "ERPTrafficMeasure", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ERPTrafficMeasure:1.0";
  }
}
