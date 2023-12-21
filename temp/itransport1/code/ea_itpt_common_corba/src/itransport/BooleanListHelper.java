package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::BooleanList
 * <li> <b>Repository Id</b> IDL:itransport/BooleanList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltboolean&gt BooleanList;
 * </pre>
 */
public final class BooleanListHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static boolean[] read (final org.omg.CORBA.portable.InputStream _input) {
    boolean[] result;
    final int $length40 = _input.read_long();
    if($length40 != 0) {
    result = new boolean[$length40];
    _input.read_boolean_array(result, 0, $length40);
    }
    else {
    result = itransport.BooleanListHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final boolean[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    _output.write_boolean_array(_vis_value, 0, _vis_value.length);
  }

  public static void insert (final org.omg.CORBA.Any any, final boolean[] _vis_value) {
    any.type(itransport.BooleanListHelper.type());
    any.insert_Streamable(new itransport.BooleanListHolder(_vis_value));
  }

  public static boolean[] extract (final org.omg.CORBA.Any any) {
    boolean[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.BooleanListHolder _vis_holder = new itransport.BooleanListHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.BooleanListHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_boolean));
          _type = _orb().create_alias_tc(id(), "BooleanList", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/BooleanList:1.0";
  }
  public final static boolean[] EMPTY_LIST = {};
}
