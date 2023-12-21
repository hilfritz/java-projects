package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/ea_itpt_main_eRMS/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structroadworkreal
 * <li> <b>Repository Id</b> IDL:itransport/structroadworkreal:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structroadworkreal {
  ...
};
 * </pre>
 */
public final class structroadworkrealHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structroadworkreal read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.structroadworkreal _result = new itransport.structroadworkreal();
    _result.num = _input.read_string();
    _result.typ = _input.read_string();
    _result.sdt_time = _input.read_longlong();
    _result.edt_time = _input.read_longlong();
    _result.road_name = _input.read_string();
    _result.dir = _input.read_string();
    _result.state = _input.read_string();
    _result.subtyp = _input.read_string();
    _result.subtyp_desc = _input.read_string();
    _result.ld1 = _input.read_string();
    _result.wpno = _input.read_string();
    _result.srvcdept = _input.read_string();
    _result.sprvsrname = _input.read_string();
    _result.sprvsrno = _input.read_string();
    _result.coords = itransport.RoadRealCoordListSeqHelper.read(_input);
    _result.coordid = _input.read_string();
    _result.comm = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structroadworkreal _vis_value) {
    _output.write_string((java.lang.String)_vis_value.num);
    _output.write_string((java.lang.String)_vis_value.typ);
    _output.write_longlong((long)_vis_value.sdt_time);
    _output.write_longlong((long)_vis_value.edt_time);
    _output.write_string((java.lang.String)_vis_value.road_name);
    _output.write_string((java.lang.String)_vis_value.dir);
    _output.write_string((java.lang.String)_vis_value.state);
    _output.write_string((java.lang.String)_vis_value.subtyp);
    _output.write_string((java.lang.String)_vis_value.subtyp_desc);
    _output.write_string((java.lang.String)_vis_value.ld1);
    _output.write_string((java.lang.String)_vis_value.wpno);
    _output.write_string((java.lang.String)_vis_value.srvcdept);
    _output.write_string((java.lang.String)_vis_value.sprvsrname);
    _output.write_string((java.lang.String)_vis_value.sprvsrno);
    itransport.RoadRealCoordListSeqHelper.write(_output, _vis_value.coords);
    _output.write_string((java.lang.String)_vis_value.coordid);
    _output.write_string((java.lang.String)_vis_value.comm);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structroadworkreal _vis_value) {
    any.insert_Streamable(new itransport.structroadworkrealHolder(_vis_value));
  }

  public static itransport.structroadworkreal extract (final org.omg.CORBA.Any any) {
    itransport.structroadworkreal _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.structroadworkrealHolder _vis_holder = new itransport.structroadworkrealHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.structroadworkrealHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[17];
          members[0] = new org.omg.CORBA.StructMember("num", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("typ", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("sdt_time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[3] = new org.omg.CORBA.StructMember("edt_time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[4] = new org.omg.CORBA.StructMember("road_name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("dir", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("state", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("subtyp", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[8] = new org.omg.CORBA.StructMember("subtyp_desc", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[9] = new org.omg.CORBA.StructMember("ld1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[10] = new org.omg.CORBA.StructMember("wpno", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[11] = new org.omg.CORBA.StructMember("srvcdept", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[12] = new org.omg.CORBA.StructMember("sprvsrname", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[13] = new org.omg.CORBA.StructMember("sprvsrno", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[14] = new org.omg.CORBA.StructMember("coords", itransport.RoadRealCoordListSeqHelper.type(), null);
          members[15] = new org.omg.CORBA.StructMember("coordid", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[16] = new org.omg.CORBA.StructMember("comm", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "structroadworkreal", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/structroadworkreal:1.0";
  }
}
