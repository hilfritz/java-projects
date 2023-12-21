package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SMLaneDataStruct
 * <li> <b>Repository Id</b> IDL:itransport/SMLaneDataStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMLaneDataStruct {
  ...
};
 * </pre>
 */
public final class SMLaneDataStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SMLaneDataStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SMLaneDataStruct _result = new itransport.SMLaneDataStruct();
    _result.ds = _input.read_octet();
    _result.volume = _input.read_ushort();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SMLaneDataStruct _vis_value) {
    _output.write_octet((byte)_vis_value.ds);
    _output.write_ushort((short)_vis_value.volume);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SMLaneDataStruct _vis_value) {
    any.insert_Streamable(new itransport.SMLaneDataStructHolder(_vis_value));
  }

  public static itransport.SMLaneDataStruct extract (final org.omg.CORBA.Any any) {
    itransport.SMLaneDataStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SMLaneDataStructHolder _vis_holder = new itransport.SMLaneDataStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SMLaneDataStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[2];
          members[0] = new org.omg.CORBA.StructMember("ds", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[1] = new org.omg.CORBA.StructMember("volume", itransport.WordHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "SMLaneDataStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SMLaneDataStruct:1.0";
  }
}
