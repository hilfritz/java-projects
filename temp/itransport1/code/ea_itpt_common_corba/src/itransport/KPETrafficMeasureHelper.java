package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_kpe_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::KPETrafficMeasure
 * <li> <b>Repository Id</b> IDL:itransport/KPETrafficMeasure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct KPETrafficMeasure {
  ...
};
 * </pre>
 */
public final class KPETrafficMeasureHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.KPETrafficMeasure read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.KPETrafficMeasure _result = new itransport.KPETrafficMeasure();
    _result.dateTime = _input.read_longlong();
    _result.linkID = _input.read_long();
    _result.speed = _input.read_long();
    _result.occ = _input.read_long();
    _result.headway = _input.read_long();
    _result.vol = _input.read_long();
    _result.vol1 = _input.read_long();
    _result.vol2 = _input.read_long();
    _result.vol3 = _input.read_long();
    _result.vol4 = _input.read_long();
    _result.vol5 = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.KPETrafficMeasure _vis_value) {
    _output.write_longlong((long)_vis_value.dateTime);
    _output.write_long((int)_vis_value.linkID);
    _output.write_long((int)_vis_value.speed);
    _output.write_long((int)_vis_value.occ);
    _output.write_long((int)_vis_value.headway);
    _output.write_long((int)_vis_value.vol);
    _output.write_long((int)_vis_value.vol1);
    _output.write_long((int)_vis_value.vol2);
    _output.write_long((int)_vis_value.vol3);
    _output.write_long((int)_vis_value.vol4);
    _output.write_long((int)_vis_value.vol5);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.KPETrafficMeasure _vis_value) {
    any.insert_Streamable(new itransport.KPETrafficMeasureHolder(_vis_value));
  }

  public static itransport.KPETrafficMeasure extract (final org.omg.CORBA.Any any) {
    itransport.KPETrafficMeasure _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.KPETrafficMeasureHolder _vis_holder = new itransport.KPETrafficMeasureHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.KPETrafficMeasureHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[11];
          members[0] = new org.omg.CORBA.StructMember("dateTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[1] = new org.omg.CORBA.StructMember("linkID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("speed", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[3] = new org.omg.CORBA.StructMember("occ", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[4] = new org.omg.CORBA.StructMember("headway", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[5] = new org.omg.CORBA.StructMember("vol", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[6] = new org.omg.CORBA.StructMember("vol1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[7] = new org.omg.CORBA.StructMember("vol2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[8] = new org.omg.CORBA.StructMember("vol3", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[9] = new org.omg.CORBA.StructMember("vol4", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[10] = new org.omg.CORBA.StructMember("vol5", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "KPETrafficMeasure", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/KPETrafficMeasure:1.0";
  }
}
