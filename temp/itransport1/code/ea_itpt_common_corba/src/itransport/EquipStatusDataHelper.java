package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EquipStatusData
 * <li> <b>Repository Id</b> IDL:itransport/EquipStatusData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EquipStatusData {
  ...
};
 * </pre>
 */
public final class EquipStatusDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.EquipStatusData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.EquipStatusData _result = new itransport.EquipStatusData();
    _result.detTime = _input.read_longlong();
    _result.equipType = _input.read_string();
    _result.equipID = _input.read_string();
    _result.codeValueSeq = itransport.EquipStatusCodeValueDataSeqHelper.read(_input);
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.EquipStatusData _vis_value) {
    _output.write_longlong((long)_vis_value.detTime);
    _output.write_string((java.lang.String)_vis_value.equipType);
    _output.write_string((java.lang.String)_vis_value.equipID);
    itransport.EquipStatusCodeValueDataSeqHelper.write(_output, _vis_value.codeValueSeq);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.EquipStatusData _vis_value) {
    any.insert_Streamable(new itransport.EquipStatusDataHolder(_vis_value));
  }

  public static itransport.EquipStatusData extract (final org.omg.CORBA.Any any) {
    itransport.EquipStatusData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.EquipStatusDataHolder _vis_holder = new itransport.EquipStatusDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.EquipStatusDataHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[4];
          members[0] = new org.omg.CORBA.StructMember("detTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[1] = new org.omg.CORBA.StructMember("equipType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("equipID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("codeValueSeq", itransport.EquipStatusCodeValueDataSeqHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "EquipStatusData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/EquipStatusData:1.0";
  }
}
