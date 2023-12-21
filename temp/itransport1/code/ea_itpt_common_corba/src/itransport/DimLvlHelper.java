package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::DimLvl
 * <li> <b>Repository Id</b> IDL:itransport/DimLvl:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct DimLvl {
  ...
};
 * </pre>
 */
public final class DimLvlHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.DimLvl read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.DimLvl _result = new itransport.DimLvl();
    _result.dimLevel = _input.read_short();
    _result.dimMode = _input.read_octet();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.DimLvl _vis_value) {
    _output.write_short((short)_vis_value.dimLevel);
    _output.write_octet((byte)_vis_value.dimMode);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.DimLvl _vis_value) {
    any.insert_Streamable(new itransport.DimLvlHolder(_vis_value));
  }

  public static itransport.DimLvl extract (final org.omg.CORBA.Any any) {
    itransport.DimLvl _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.DimLvlHolder _vis_holder = new itransport.DimLvlHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.DimLvlHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("dimLevel", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[1] = new org.omg.CORBA.StructMember("dimMode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          _type = _orb().create_struct_tc(id(), "DimLvl", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/DimLvl:1.0";
  }
}
