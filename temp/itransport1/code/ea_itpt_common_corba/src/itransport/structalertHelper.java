package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structalert
 * <li> <b>Repository Id</b> IDL:itransport/structalert:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structalert {
  ...
};
 * </pre>
 */
public final class structalertHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structalert read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.structalert _result = new itransport.structalert();
    _result.id = _input.read_string();
    _result.s_date = _input.read_long();
    _result.s_time = _input.read_long();
    _result.e_date = _input.read_long();
    _result.e_time = _input.read_long();
    _result.equip_id = _input.read_string();
    _result.link_id = _input.read_long();
    _result.node_id = _input.read_long();
    _result.status = _input.read_octet();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structalert _vis_value) {
    _output.write_string((java.lang.String)_vis_value.id);
    _output.write_long((int)_vis_value.s_date);
    _output.write_long((int)_vis_value.s_time);
    _output.write_long((int)_vis_value.e_date);
    _output.write_long((int)_vis_value.e_time);
    _output.write_string((java.lang.String)_vis_value.equip_id);
    _output.write_long((int)_vis_value.link_id);
    _output.write_long((int)_vis_value.node_id);
    _output.write_octet((byte)_vis_value.status);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structalert _vis_value) {
    any.insert_Streamable(new itransport.structalertHolder(_vis_value));
  }

  public static itransport.structalert extract (final org.omg.CORBA.Any any) {
    itransport.structalert _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.structalertHolder _vis_holder = new itransport.structalertHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.structalertHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[9];
          members[0] = new org.omg.CORBA.StructMember("id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("s_date", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("s_time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[3] = new org.omg.CORBA.StructMember("e_date", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[4] = new org.omg.CORBA.StructMember("e_time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[5] = new org.omg.CORBA.StructMember("equip_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("link_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[7] = new org.omg.CORBA.StructMember("node_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[8] = new org.omg.CORBA.StructMember("status", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          _type = _orb().create_struct_tc(id(), "structalert", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/structalert:1.0";
  }
}
