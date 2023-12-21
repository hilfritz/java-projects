package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LabelData
 * <li> <b>Repository Id</b> IDL:itransport/LabelData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LabelData {
  ...
};
 * </pre>
 */
public final class LabelDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.LabelData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.LabelData _result = new itransport.LabelData();
    _result.labeID = _input.read_short();
    _result.labelDesc = _input.read_string();
    _result.displaySeq = _input.read_short();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.LabelData _vis_value) {
    _output.write_short((short)_vis_value.labeID);
    _output.write_string((java.lang.String)_vis_value.labelDesc);
    _output.write_short((short)_vis_value.displaySeq);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.LabelData _vis_value) {
    any.insert_Streamable(new itransport.LabelDataHolder(_vis_value));
  }

  public static itransport.LabelData extract (final org.omg.CORBA.Any any) {
    itransport.LabelData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.LabelDataHolder _vis_holder = new itransport.LabelDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.LabelDataHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[3];
          members[0] = new org.omg.CORBA.StructMember("labeID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[1] = new org.omg.CORBA.StructMember("labelDesc", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("displaySeq", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          _type = _orb().create_struct_tc(id(), "LabelData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/LabelData:1.0";
  }
}
