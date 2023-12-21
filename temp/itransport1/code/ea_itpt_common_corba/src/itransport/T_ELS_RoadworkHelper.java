package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_Roadwork
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_Roadwork:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS_Roadwork {
  ...
};
 * </pre>
 */
public final class T_ELS_RoadworkHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.T_ELS_Roadwork read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.T_ELS_Roadwork _result = new itransport.T_ELS_Roadwork();
    _result.ELSID = _input.read_long();
    _result.Permit = _input.read_string();
    _result.Contractor = _input.read_string();
    _result.Supervisor = _input.read_string();
    _result.Handphone = _input.read_string();
    _result.RoadworkType = _input.read_long();
    _result.MaintComment = _input.read_string();
    _result.RepairComment = _input.read_string();
    _result.TypeOther = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.T_ELS_Roadwork _vis_value) {
    _output.write_long((int)_vis_value.ELSID);
    _output.write_string((java.lang.String)_vis_value.Permit);
    _output.write_string((java.lang.String)_vis_value.Contractor);
    _output.write_string((java.lang.String)_vis_value.Supervisor);
    _output.write_string((java.lang.String)_vis_value.Handphone);
    _output.write_long((int)_vis_value.RoadworkType);
    _output.write_string((java.lang.String)_vis_value.MaintComment);
    _output.write_string((java.lang.String)_vis_value.RepairComment);
    _output.write_string((java.lang.String)_vis_value.TypeOther);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.T_ELS_Roadwork _vis_value) {
    any.insert_Streamable(new itransport.T_ELS_RoadworkHolder(_vis_value));
  }

  public static itransport.T_ELS_Roadwork extract (final org.omg.CORBA.Any any) {
    itransport.T_ELS_Roadwork _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.T_ELS_RoadworkHolder _vis_holder = new itransport.T_ELS_RoadworkHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.T_ELS_RoadworkHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[9];
          members[0] = new org.omg.CORBA.StructMember("ELSID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("Permit", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("Contractor", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("Supervisor", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("Handphone", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("RoadworkType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[6] = new org.omg.CORBA.StructMember("MaintComment", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("RepairComment", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[8] = new org.omg.CORBA.StructMember("TypeOther", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "T_ELS_Roadwork", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/T_ELS_Roadwork:1.0";
  }
}
