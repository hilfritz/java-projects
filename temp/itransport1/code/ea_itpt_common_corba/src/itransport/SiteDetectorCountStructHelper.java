package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteDetectorCountStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteDetectorCountStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteDetectorCountStruct {
  ...
};
 * </pre>
 */
public final class SiteDetectorCountStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteDetectorCountStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SiteDetectorCountStruct _result = new itransport.SiteDetectorCountStruct();
    _result.siteId = _input.read_ushort();
    _result.detCounts = itransport.DetectorCountSeqHelper.read(_input);
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteDetectorCountStruct _vis_value) {
    _output.write_ushort((short)_vis_value.siteId);
    itransport.DetectorCountSeqHelper.write(_output, _vis_value.detCounts);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteDetectorCountStruct _vis_value) {
    any.insert_Streamable(new itransport.SiteDetectorCountStructHolder(_vis_value));
  }

  public static itransport.SiteDetectorCountStruct extract (final org.omg.CORBA.Any any) {
    itransport.SiteDetectorCountStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteDetectorCountStructHolder _vis_holder = new itransport.SiteDetectorCountStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SiteDetectorCountStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("siteId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[1] = new org.omg.CORBA.StructMember("detCounts", itransport.DetectorCountSeqHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "SiteDetectorCountStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteDetectorCountStruct:1.0";
  }
}
