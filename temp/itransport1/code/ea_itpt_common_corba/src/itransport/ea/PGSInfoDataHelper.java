package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::PGSInfoData
 * <li> <b>Repository Id</b> IDL:itransport/ea/PGSInfoData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PGSInfoData {
  ...
};
 * </pre>
 */
public final class PGSInfoDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ea.PGSInfoData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.ea.PGSInfoData _result = new itransport.ea.PGSInfoData();
    _result.cmsID = _input.read_string();
    _result.linkId = _input.read_long();
    _result.area = _input.read_string();
    _result.locationDesc = _input.read_string();
    _result.capacity = _input.read_long();
    _result.avaiLots = _input.read_long();
    _result.detTime = _input.read_longlong();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ea.PGSInfoData _vis_value) {
    _output.write_string((java.lang.String)_vis_value.cmsID);
    _output.write_long((int)_vis_value.linkId);
    _output.write_string((java.lang.String)_vis_value.area);
    _output.write_string((java.lang.String)_vis_value.locationDesc);
    _output.write_long((int)_vis_value.capacity);
    _output.write_long((int)_vis_value.avaiLots);
    _output.write_longlong((long)_vis_value.detTime);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ea.PGSInfoData _vis_value) {
    any.insert_Streamable(new itransport.ea.PGSInfoDataHolder(_vis_value));
  }

  public static itransport.ea.PGSInfoData extract (final org.omg.CORBA.Any any) {
    itransport.ea.PGSInfoData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ea.PGSInfoDataHolder _vis_holder = new itransport.ea.PGSInfoDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.ea.PGSInfoDataHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[7];
          members[0] = new org.omg.CORBA.StructMember("cmsID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("linkId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("area", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("locationDesc", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("capacity", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[5] = new org.omg.CORBA.StructMember("avaiLots", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[6] = new org.omg.CORBA.StructMember("detTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          _type = _orb().create_struct_tc(id(), "PGSInfoData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ea/PGSInfoData:1.0";
  }
}
