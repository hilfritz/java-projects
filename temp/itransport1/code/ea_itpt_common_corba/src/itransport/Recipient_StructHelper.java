package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Recipient_Struct
 * <li> <b>Repository Id</b> IDL:itransport/Recipient_Struct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Recipient_Struct {
  ...
};
 * </pre>
 */
public final class Recipient_StructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.Recipient_Struct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.Recipient_Struct _result = new itransport.Recipient_Struct();
    _result.mr = _input.read_long();
    _result.name = _input.read_string();
    _result.fname = _input.read_string();
    _result.nbfax = _input.read_string();
    _result.nbpager = _input.read_string();
    _result.nbtel1 = _input.read_string();
    _result.nbtel2 = _input.read_string();
    _result.nbtel3 = _input.read_string();
    _result.grplabel = _input.read_string();
    _result.diflabel = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.Recipient_Struct _vis_value) {
    _output.write_long((int)_vis_value.mr);
    _output.write_string((java.lang.String)_vis_value.name);
    _output.write_string((java.lang.String)_vis_value.fname);
    _output.write_string((java.lang.String)_vis_value.nbfax);
    _output.write_string((java.lang.String)_vis_value.nbpager);
    _output.write_string((java.lang.String)_vis_value.nbtel1);
    _output.write_string((java.lang.String)_vis_value.nbtel2);
    _output.write_string((java.lang.String)_vis_value.nbtel3);
    _output.write_string((java.lang.String)_vis_value.grplabel);
    _output.write_string((java.lang.String)_vis_value.diflabel);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.Recipient_Struct _vis_value) {
    any.insert_Streamable(new itransport.Recipient_StructHolder(_vis_value));
  }

  public static itransport.Recipient_Struct extract (final org.omg.CORBA.Any any) {
    itransport.Recipient_Struct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.Recipient_StructHolder _vis_holder = new itransport.Recipient_StructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.Recipient_StructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[10];
          members[0] = new org.omg.CORBA.StructMember("mr", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("fname", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("nbfax", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("nbpager", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("nbtel1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("nbtel2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("nbtel3", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[8] = new org.omg.CORBA.StructMember("grplabel", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[9] = new org.omg.CORBA.StructMember("diflabel", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "Recipient_Struct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Recipient_Struct:1.0";
  }
}
