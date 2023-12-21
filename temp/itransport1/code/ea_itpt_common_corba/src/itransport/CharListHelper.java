package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::CharList
 * <li> <b>Repository Id</b> IDL:itransport/CharList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltwchar&gt CharList;
 * </pre>
 */
public final class CharListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static char[] read (final org.omg.CORBA.portable.InputStream _input) {
    char[] result;
    final int $length41 = _input.read_long();
    if($length41 != 0) {
    result = new char[$length41];
    _input.read_wchar_array(result, 0, $length41);
    }
    else {
    result = itransport.CharListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final char[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    _output.write_wchar_array(_vis_value, 0, _vis_value.length);
  }

  public static void insert (final org.omg.CORBA.Any any, final char[] _vis_value) {
    any.type(itransport.CharListHelper.type());
    any.insert_Streamable(new itransport.CharListHolder(_vis_value));
  }

  public static char[] extract (final org.omg.CORBA.Any any) {
    char[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.CharListHolder _vis_holder = new itransport.CharListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.CharListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_wchar));
          _type = _orb().create_alias_tc(id(), "CharList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/CharList:1.0";
  }
  public final static char[] EMPTY_LIST = {};
}
