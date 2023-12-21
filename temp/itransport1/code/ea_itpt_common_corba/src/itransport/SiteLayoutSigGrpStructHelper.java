package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutSigGrpStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutSigGrpStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteLayoutSigGrpStruct {
  ...
};
 * </pre>
 */
public final class SiteLayoutSigGrpStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteLayoutSigGrpStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SiteLayoutSigGrpStruct _result = new itransport.SiteLayoutSigGrpStruct();
    _result.sigGrpNo = _input.read_string();
    _result.grpDirnType = _input.read_ushort();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteLayoutSigGrpStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.sigGrpNo);
    _output.write_ushort((short)_vis_value.grpDirnType);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteLayoutSigGrpStruct _vis_value) {
    any.insert_Streamable(new itransport.SiteLayoutSigGrpStructHolder(_vis_value));
  }

  public static itransport.SiteLayoutSigGrpStruct extract (final org.omg.CORBA.Any any) {
    itransport.SiteLayoutSigGrpStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteLayoutSigGrpStructHolder _vis_holder = new itransport.SiteLayoutSigGrpStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SiteLayoutSigGrpStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("sigGrpNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("grpDirnType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          _type = _orb().create_struct_tc(id(), "SiteLayoutSigGrpStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteLayoutSigGrpStruct:1.0";
  }
}
