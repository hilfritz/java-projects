package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structKPEFusedData
 * <li> <b>Repository Id</b> IDL:itransport/structKPEFusedData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structKPEFusedData {
  ...
};
 * </pre>
 */
public final class structKPEFusedDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structKPEFusedData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.structKPEFusedData _result = new itransport.structKPEFusedData();
    _result.data_time = _input.read_longlong();
    _result.link_id = _input.read_long();
    _result.speed = _input.read_long();
    _result.vol = _input.read_long();
    _result.occ = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structKPEFusedData _vis_value) {
    _output.write_longlong((long)_vis_value.data_time);
    _output.write_long((int)_vis_value.link_id);
    _output.write_long((int)_vis_value.speed);
    _output.write_long((int)_vis_value.vol);
    _output.write_long((int)_vis_value.occ);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structKPEFusedData _vis_value) {
    any.insert_Streamable(new itransport.structKPEFusedDataHolder(_vis_value));
  }

  public static itransport.structKPEFusedData extract (final org.omg.CORBA.Any any) {
    itransport.structKPEFusedData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.structKPEFusedDataHolder _vis_holder = new itransport.structKPEFusedDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.structKPEFusedDataHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("data_time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[1] = new org.omg.CORBA.StructMember("link_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("speed", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[3] = new org.omg.CORBA.StructMember("vol", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[4] = new org.omg.CORBA.StructMember("occ", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "structKPEFusedData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/structKPEFusedData:1.0";
  }
}
