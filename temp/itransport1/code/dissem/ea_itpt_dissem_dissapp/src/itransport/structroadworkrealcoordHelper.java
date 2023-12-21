package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/itpt_workspace/OIM_main/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structroadworkrealcoord
 * <li> <b>Repository Id</b> IDL:itransport/structroadworkrealcoord:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structroadworkrealcoord {
  ...
};
 * </pre>
 */
public final class structroadworkrealcoordHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structroadworkrealcoord read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.structroadworkrealcoord _result = new itransport.structroadworkrealcoord();
    _result.id = _input.read_string();
    _result.event_log_sheet = _input.read_string();
    _result.seq = _input.read_string();
    _result.xcoord = _input.read_string();
    _result.ycoord = _input.read_string();
    _result.length = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structroadworkrealcoord _vis_value) {
    _output.write_string((java.lang.String)_vis_value.id);
    _output.write_string((java.lang.String)_vis_value.event_log_sheet);
    _output.write_string((java.lang.String)_vis_value.seq);
    _output.write_string((java.lang.String)_vis_value.xcoord);
    _output.write_string((java.lang.String)_vis_value.ycoord);
    _output.write_string((java.lang.String)_vis_value.length);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structroadworkrealcoord _vis_value) {
    any.insert_Streamable(new itransport.structroadworkrealcoordHolder(_vis_value));
  }

  public static itransport.structroadworkrealcoord extract (final org.omg.CORBA.Any any) {
    itransport.structroadworkrealcoord _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.structroadworkrealcoordHolder _vis_holder = new itransport.structroadworkrealcoordHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.structroadworkrealcoordHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[6];
          members[0] = new org.omg.CORBA.StructMember("id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("event_log_sheet", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("seq", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("xcoord", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("ycoord", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("length", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "structroadworkrealcoord", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/structroadworkrealcoord:1.0";
  }
}
