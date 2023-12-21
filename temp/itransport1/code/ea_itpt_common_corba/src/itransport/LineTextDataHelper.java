package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LineTextData
 * <li> <b>Repository Id</b> IDL:itransport/LineTextData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LineTextData {
  ...
};
 * </pre>
 */
public final class LineTextDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.LineTextData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.LineTextData _result = new itransport.LineTextData();
    _result.colorMsg = _input.read_string();
    _result.textMsg = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.LineTextData _vis_value) {
    _output.write_string((java.lang.String)_vis_value.colorMsg);
    _output.write_string((java.lang.String)_vis_value.textMsg);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.LineTextData _vis_value) {
    any.insert_Streamable(new itransport.LineTextDataHolder(_vis_value));
  }

  public static itransport.LineTextData extract (final org.omg.CORBA.Any any) {
    itransport.LineTextData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.LineTextDataHolder _vis_holder = new itransport.LineTextDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.LineTextDataHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("colorMsg", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("textMsg", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "LineTextData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/LineTextData:1.0";
  }
}
