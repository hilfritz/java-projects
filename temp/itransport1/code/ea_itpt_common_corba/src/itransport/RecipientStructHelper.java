package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RecipientStruct
 * <li> <b>Repository Id</b> IDL:itransport/RecipientStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RecipientStruct {
  ...
};
 * </pre>
 */
public final class RecipientStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.RecipientStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.RecipientStruct _result = new itransport.RecipientStruct();
    _result.NAME = _input.read_string();
    _result.SALUTATION = _input.read_string();
    _result.ORGANIZATION = _input.read_string();
    _result.PGR_NO = _input.read_string();
    _result.FAX_NO = _input.read_string();
    _result.PHONE_NO = _input.read_string();
    _result.HANDPHONE = _input.read_string();
    _result.DESIGNATION = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.RecipientStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.NAME);
    _output.write_string((java.lang.String)_vis_value.SALUTATION);
    _output.write_string((java.lang.String)_vis_value.ORGANIZATION);
    _output.write_string((java.lang.String)_vis_value.PGR_NO);
    _output.write_string((java.lang.String)_vis_value.FAX_NO);
    _output.write_string((java.lang.String)_vis_value.PHONE_NO);
    _output.write_string((java.lang.String)_vis_value.HANDPHONE);
    _output.write_string((java.lang.String)_vis_value.DESIGNATION);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.RecipientStruct _vis_value) {
    any.insert_Streamable(new itransport.RecipientStructHolder(_vis_value));
  }

  public static itransport.RecipientStruct extract (final org.omg.CORBA.Any any) {
    itransport.RecipientStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.RecipientStructHolder _vis_holder = new itransport.RecipientStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.RecipientStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[8];
          members[0] = new org.omg.CORBA.StructMember("NAME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("SALUTATION", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("ORGANIZATION", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("PGR_NO", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("FAX_NO", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("PHONE_NO", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("HANDPHONE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("DESIGNATION", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "RecipientStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/RecipientStruct:1.0";
  }
}
