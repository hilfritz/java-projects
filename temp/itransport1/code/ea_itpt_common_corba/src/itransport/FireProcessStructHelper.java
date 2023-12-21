package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FireProcessStruct
 * <li> <b>Repository Id</b> IDL:itransport/FireProcessStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FireProcessStruct {
  ...
};
 * </pre>
 */
public final class FireProcessStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.FireProcessStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.FireProcessStruct _result = new itransport.FireProcessStruct();
    _result.exits = _input.read_long();
    _result.fire_zone = _input.read_long();
    _result.pp_id = _input.read_long();
    _result.pp = _input.read_string();
    _result.exec_id = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.FireProcessStruct _vis_value) {
    _output.write_long((int)_vis_value.exits);
    _output.write_long((int)_vis_value.fire_zone);
    _output.write_long((int)_vis_value.pp_id);
    _output.write_string((java.lang.String)_vis_value.pp);
    _output.write_string((java.lang.String)_vis_value.exec_id);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.FireProcessStruct _vis_value) {
    any.insert_Streamable(new itransport.FireProcessStructHolder(_vis_value));
  }

  public static itransport.FireProcessStruct extract (final org.omg.CORBA.Any any) {
    itransport.FireProcessStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.FireProcessStructHolder _vis_holder = new itransport.FireProcessStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.FireProcessStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("exits", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("fire_zone", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("pp_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[3] = new org.omg.CORBA.StructMember("pp", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("exec_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "FireProcessStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/FireProcessStruct:1.0";
  }
}
