package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IRELSIDStruct
 * <li> <b>Repository Id</b> IDL:itransport/IRELSIDStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IRELSIDStruct {
  ...
};
 * </pre>
 */
public final class IRELSIDStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IRELSIDStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.IRELSIDStruct _result = new itransport.IRELSIDStruct();
    _result.ir_id = _input.read_long();
    _result.els_id1 = _input.read_long();
    _result.els_id2 = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IRELSIDStruct _vis_value) {
    _output.write_long((int)_vis_value.ir_id);
    _output.write_long((int)_vis_value.els_id1);
    _output.write_long((int)_vis_value.els_id2);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IRELSIDStruct _vis_value) {
    any.insert_Streamable(new itransport.IRELSIDStructHolder(_vis_value));
  }

  public static itransport.IRELSIDStruct extract (final org.omg.CORBA.Any any) {
    itransport.IRELSIDStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IRELSIDStructHolder _vis_holder = new itransport.IRELSIDStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.IRELSIDStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[3];
          members[0] = new org.omg.CORBA.StructMember("ir_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("els_id1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("els_id2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "IRELSIDStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IRELSIDStruct:1.0";
  }
}
