package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PredefPlanData
 * <li> <b>Repository Id</b> IDL:itransport/PredefPlanData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PredefPlanData {
  ...
};
 * </pre>
 */
public final class PredefPlanDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.PredefPlanData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.PredefPlanData _result = new itransport.PredefPlanData();
    _result.ppID = _input.read_long();
    _result.ppDesc = _input.read_string();
    _result.ppType = _input.read_short();
    _result.externalID = _input.read_long();
    _result.inhibition = _input.read_short();
    _result.fireMode = _input.read_short();
    _result.deactivation = _input.read_short();
    _result.cmdList = itransport.PPCmdDataSeqHelper.read(_input);
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.PredefPlanData _vis_value) {
    _output.write_long((int)_vis_value.ppID);
    _output.write_string((java.lang.String)_vis_value.ppDesc);
    _output.write_short((short)_vis_value.ppType);
    _output.write_long((int)_vis_value.externalID);
    _output.write_short((short)_vis_value.inhibition);
    _output.write_short((short)_vis_value.fireMode);
    _output.write_short((short)_vis_value.deactivation);
    itransport.PPCmdDataSeqHelper.write(_output, _vis_value.cmdList);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.PredefPlanData _vis_value) {
    any.insert_Streamable(new itransport.PredefPlanDataHolder(_vis_value));
  }

  public static itransport.PredefPlanData extract (final org.omg.CORBA.Any any) {
    itransport.PredefPlanData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.PredefPlanDataHolder _vis_holder = new itransport.PredefPlanDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.PredefPlanDataHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("ppID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("ppDesc", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("ppType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[3] = new org.omg.CORBA.StructMember("externalID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[4] = new org.omg.CORBA.StructMember("inhibition", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[5] = new org.omg.CORBA.StructMember("fireMode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[6] = new org.omg.CORBA.StructMember("deactivation", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[7] = new org.omg.CORBA.StructMember("cmdList", itransport.PPCmdDataSeqHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "PredefPlanData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/PredefPlanData:1.0";
  }
}
