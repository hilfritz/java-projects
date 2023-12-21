package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/RP147/Code/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structPubCCTVInfo
 * <li> <b>Repository Id</b> IDL:itransport/structPubCCTVInfo:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structPubCCTVInfo {
  ...
};
 * </pre>
 */
public final class structPubCCTVInfoHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structPubCCTVInfo read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.structPubCCTVInfo _result = new itransport.structPubCCTVInfo();
    _result.ID = _input.read_string();
    _result.RD_NAME = _input.read_string();
    _result.PUB_X = _input.read_float();
    _result.PUB_Y = _input.read_float();
    _result.ITPT_X = _input.read_float();
    _result.ITPT_Y = _input.read_float();
    _result.DIST = _input.read_float();
    _result.LAT = _input.read_float();
    _result.LON = _input.read_float();
    _result.URL_SOURCE = _input.read_string();
    _result.URL_BIG = _input.read_string();
    _result.URL_SMALL = _input.read_string();
    _result.PUB_DATE = _input.read_longlong();
    _result.RETRIEVAL_DATE = _input.read_longlong();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structPubCCTVInfo _vis_value) {
    _output.write_string((java.lang.String)_vis_value.ID);
    _output.write_string((java.lang.String)_vis_value.RD_NAME);
    _output.write_float((float)_vis_value.PUB_X);
    _output.write_float((float)_vis_value.PUB_Y);
    _output.write_float((float)_vis_value.ITPT_X);
    _output.write_float((float)_vis_value.ITPT_Y);
    _output.write_float((float)_vis_value.DIST);
    _output.write_float((float)_vis_value.LAT);
    _output.write_float((float)_vis_value.LON);
    _output.write_string((java.lang.String)_vis_value.URL_SOURCE);
    _output.write_string((java.lang.String)_vis_value.URL_BIG);
    _output.write_string((java.lang.String)_vis_value.URL_SMALL);
    _output.write_longlong((long)_vis_value.PUB_DATE);
    _output.write_longlong((long)_vis_value.RETRIEVAL_DATE);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structPubCCTVInfo _vis_value) {
    any.insert_Streamable(new itransport.structPubCCTVInfoHolder(_vis_value));
  }

  public static itransport.structPubCCTVInfo extract (final org.omg.CORBA.Any any) {
    itransport.structPubCCTVInfo _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.structPubCCTVInfoHolder _vis_holder = new itransport.structPubCCTVInfoHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.structPubCCTVInfoHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[14];
          members[0] = new org.omg.CORBA.StructMember("ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("RD_NAME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("PUB_X", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[3] = new org.omg.CORBA.StructMember("PUB_Y", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[4] = new org.omg.CORBA.StructMember("ITPT_X", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[5] = new org.omg.CORBA.StructMember("ITPT_Y", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[6] = new org.omg.CORBA.StructMember("DIST", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[7] = new org.omg.CORBA.StructMember("LAT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[8] = new org.omg.CORBA.StructMember("LON", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[9] = new org.omg.CORBA.StructMember("URL_SOURCE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[10] = new org.omg.CORBA.StructMember("URL_BIG", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[11] = new org.omg.CORBA.StructMember("URL_SMALL", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[12] = new org.omg.CORBA.StructMember("PUB_DATE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[13] = new org.omg.CORBA.StructMember("RETRIEVAL_DATE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          _type = _orb().create_struct_tc(id(), "structPubCCTVInfo", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/structPubCCTVInfo:1.0";
  }
}
