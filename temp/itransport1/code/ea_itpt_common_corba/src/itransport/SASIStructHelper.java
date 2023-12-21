package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SASIStruct
 * <li> <b>Repository Id</b> IDL:itransport/SASIStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SASIStruct {
  ...
};
 * </pre>
 */
public final class SASIStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SASIStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SASIStruct _result = new itransport.SASIStruct();
    _result.saNo = _input.read_ushort();
    _result.siNo = _input.read_ushort();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SASIStruct _vis_value) {
    _output.write_ushort((short)_vis_value.saNo);
    _output.write_ushort((short)_vis_value.siNo);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SASIStruct _vis_value) {
    any.insert_Streamable(new itransport.SASIStructHolder(_vis_value));
  }

  public static itransport.SASIStruct extract (final org.omg.CORBA.Any any) {
    itransport.SASIStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SASIStructHolder _vis_holder = new itransport.SASIStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SASIStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("saNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[1] = new org.omg.CORBA.StructMember("siNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          _type = _orb().create_struct_tc(id(), "SASIStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SASIStruct:1.0";
  }
}
